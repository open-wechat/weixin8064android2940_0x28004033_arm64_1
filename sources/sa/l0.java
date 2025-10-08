package sa;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.stats.ConnectionTracker;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public final class l0 implements ServiceConnection {

    /* renamed from: f */
    public q0 f354157f;

    /* renamed from: i */
    public final /* synthetic */ j0 f354160i;

    /* renamed from: d */
    public int f354155d = 0;

    /* renamed from: e */
    public final Messenger f354156e = new Messenger(new Handler(Looper.getMainLooper(), new Handler.Callback(this) { // from class: sa.m0

        /* renamed from: d, reason: collision with root package name */
        public final l0 f354169d;

        {
            this.f354169d = this;
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            l0 l0Var = this.f354169d;
            l0Var.getClass();
            int i16 = message.arg1;
            Log.isLoggable("MessengerIpcClient", 3);
            synchronized (l0Var) {
                c cVar = (c) l0Var.f354159h.get(i16);
                if (cVar == null) {
                    return true;
                }
                l0Var.f354159h.remove(i16);
                l0Var.c();
                Bundle data = message.getData();
                if (data.getBoolean("unsupported", false)) {
                    cVar.b(new d(4, "Not supported by GmsCore"));
                    return true;
                }
                cVar.c(data);
                return true;
            }
        }
    }));

    /* renamed from: g */
    public final Queue f354158g = new ArrayDeque();

    /* renamed from: h */
    public final SparseArray f354159h = new SparseArray();

    public l0(j0 j0Var, k0 k0Var) {
        this.f354160i = j0Var;
    }

    public final synchronized void a(int i16, String str) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String strValueOf = String.valueOf(str);
            if (strValueOf.length() != 0) {
                "Disconnected: ".concat(strValueOf);
            }
        }
        int i17 = this.f354155d;
        if (i17 == 0) {
            throw new IllegalStateException();
        }
        if (i17 != 1 && i17 != 2) {
            if (i17 == 3) {
                this.f354155d = 4;
                return;
            } else {
                if (i17 == 4) {
                    return;
                }
                int i18 = this.f354155d;
                StringBuilder sb6 = new StringBuilder(26);
                sb6.append("Unknown state: ");
                sb6.append(i18);
                throw new IllegalStateException(sb6.toString());
            }
        }
        Log.isLoggable("MessengerIpcClient", 2);
        this.f354155d = 4;
        ConnectionTracker.getInstance().unbindService(this.f354160i.f354147a, this);
        d dVar = new d(i16, str);
        Iterator it = ((ArrayDeque) this.f354158g).iterator();
        while (it.hasNext()) {
            ((c) it.next()).b(dVar);
        }
        ((ArrayDeque) this.f354158g).clear();
        for (int i19 = 0; i19 < this.f354159h.size(); i19++) {
            ((c) this.f354159h.valueAt(i19)).b(dVar);
        }
        this.f354159h.clear();
    }

    public final synchronized boolean b(c cVar) {
        int i16 = this.f354155d;
        if (i16 == 0) {
            ((ArrayDeque) this.f354158g).add(cVar);
            Preconditions.checkState(this.f354155d == 0);
            Log.isLoggable("MessengerIpcClient", 2);
            this.f354155d = 1;
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            if (ConnectionTracker.getInstance().bindService(this.f354160i.f354147a, intent, this, 1)) {
                this.f354160i.f354148b.schedule(new Runnable(this) { // from class: sa.n0

                    /* renamed from: d, reason: collision with root package name */
                    public final l0 f354171d;

                    {
                        this.f354171d = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        l0 l0Var = this.f354171d;
                        synchronized (l0Var) {
                            if (l0Var.f354155d == 1) {
                                l0Var.a(1, "Timed out while binding");
                            }
                        }
                    }
                }, 30L, TimeUnit.SECONDS);
            } else {
                a(0, "Unable to bind to service");
            }
            return true;
        }
        if (i16 == 1) {
            ((ArrayDeque) this.f354158g).add(cVar);
            return true;
        }
        if (i16 == 2) {
            ((ArrayDeque) this.f354158g).add(cVar);
            this.f354160i.f354148b.execute(new o0(this));
            return true;
        }
        if (i16 != 3 && i16 != 4) {
            int i17 = this.f354155d;
            StringBuilder sb6 = new StringBuilder(26);
            sb6.append("Unknown state: ");
            sb6.append(i17);
            throw new IllegalStateException(sb6.toString());
        }
        return false;
    }

    public final synchronized void c() {
        if (this.f354155d == 2 && ((ArrayDeque) this.f354158g).isEmpty() && this.f354159h.size() == 0) {
            Log.isLoggable("MessengerIpcClient", 2);
            this.f354155d = 3;
            ConnectionTracker.getInstance().unbindService(this.f354160i.f354147a, this);
        }
    }

    @Override // android.content.ServiceConnection
    public final synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Log.isLoggable("MessengerIpcClient", 2);
        if (iBinder == null) {
            a(0, "Null service connection");
            return;
        }
        try {
            this.f354157f = new q0(iBinder);
            this.f354155d = 2;
            this.f354160i.f354148b.execute(new o0(this));
        } catch (RemoteException e16) {
            a(0, e16.getMessage());
        }
    }

    @Override // android.content.ServiceConnection
    public final synchronized void onServiceDisconnected(ComponentName componentName) {
        Log.isLoggable("MessengerIpcClient", 2);
        a(2, "Service disconnected");
    }
}
