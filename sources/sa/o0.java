package sa;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import com.google.firebase.iid.zzi;
import java.util.ArrayDeque;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public final /* synthetic */ class o0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final l0 f354177d;

    public o0(l0 l0Var) {
        this.f354177d = l0Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws RemoteException {
        final l0 l0Var = this.f354177d;
        while (true) {
            synchronized (l0Var) {
                if (l0Var.f354155d != 2) {
                    return;
                }
                if (((ArrayDeque) l0Var.f354158g).isEmpty()) {
                    l0Var.c();
                    return;
                }
                final c cVar = (c) ((ArrayDeque) l0Var.f354158g).poll();
                l0Var.f354159h.put(cVar.f354121a, cVar);
                l0Var.f354160i.f354148b.schedule(new Runnable(l0Var, cVar) { // from class: sa.p0

                    /* renamed from: d, reason: collision with root package name */
                    public final l0 f354182d;

                    /* renamed from: e, reason: collision with root package name */
                    public final c f354183e;

                    {
                        this.f354182d = l0Var;
                        this.f354183e = cVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        l0 l0Var2 = this.f354182d;
                        int i16 = this.f354183e.f354121a;
                        synchronized (l0Var2) {
                            c cVar2 = (c) l0Var2.f354159h.get(i16);
                            if (cVar2 != null) {
                                l0Var2.f354159h.remove(i16);
                                cVar2.b(new d(3, "Timed out waiting for response"));
                                l0Var2.c();
                            }
                        }
                    }
                }, 30L, TimeUnit.SECONDS);
                if (Log.isLoggable("MessengerIpcClient", 3)) {
                    new StringBuilder(String.valueOf(cVar).length() + 8);
                }
                Context context = l0Var.f354160i.f354147a;
                Messenger messenger = l0Var.f354156e;
                Message messageObtain = Message.obtain();
                messageObtain.what = cVar.f354123c;
                messageObtain.arg1 = cVar.f354121a;
                messageObtain.replyTo = messenger;
                Bundle bundle = new Bundle();
                bundle.putBoolean("oneWay", cVar.d());
                bundle.putString("pkg", context.getPackageName());
                bundle.putBundle("data", cVar.f354124d);
                messageObtain.setData(bundle);
                try {
                    q0 q0Var = l0Var.f354157f;
                    Messenger messenger2 = q0Var.f354189a;
                    if (messenger2 != null) {
                        messenger2.send(messageObtain);
                    } else {
                        zzi zziVar = q0Var.f354190b;
                        if (zziVar == null) {
                            throw new IllegalStateException("Both messengers are null");
                        }
                        Messenger messenger3 = zziVar.f26297d;
                        messenger3.getClass();
                        messenger3.send(messageObtain);
                    }
                } catch (RemoteException e16) {
                    l0Var.a(2, e16.getMessage());
                }
            }
        }
    }
}
