package com.google.android.gms.iid;

import android.content.ComponentName;
import android.content.Context;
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
final class zzt implements ServiceConnection {
    int state;
    final Messenger zzcc;
    zzy zzcd;
    final Queue<zzz<?>> zzce;
    final SparseArray<zzz<?>> zzcf;
    final /* synthetic */ zzr zzcg;

    private zzt(zzr zzrVar) {
        this.zzcg = zzrVar;
        this.state = 0;
        this.zzcc = new Messenger(new Handler(Looper.getMainLooper(), new Handler.Callback(this) { // from class: com.google.android.gms.iid.zzu
            private final zzt zzch;

            {
                this.zzch = this;
            }

            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.zzch.zzd(message);
            }
        }));
        this.zzce = new ArrayDeque();
        this.zzcf = new SparseArray<>();
    }

    private final void zzr() {
        this.zzcg.zzbz.execute(new Runnable(this) { // from class: com.google.android.gms.iid.zzw
            private final zzt zzch;

            {
                this.zzch = this;
            }

            @Override // java.lang.Runnable
            public final void run() throws RemoteException {
                final zzt zztVar = this.zzch;
                while (true) {
                    synchronized (zztVar) {
                        if (zztVar.state != 2) {
                            return;
                        }
                        if (zztVar.zzce.isEmpty()) {
                            zztVar.zzs();
                            return;
                        }
                        final zzz<?> zzzVarPoll = zztVar.zzce.poll();
                        zztVar.zzcf.put(zzzVarPoll.zzck, zzzVarPoll);
                        zztVar.zzcg.zzbz.schedule(new Runnable(zztVar, zzzVarPoll) { // from class: com.google.android.gms.iid.zzx
                            private final zzt zzch;
                            private final zzz zzci;

                            {
                                this.zzch = zztVar;
                                this.zzci = zzzVarPoll;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.zzch.zzg(this.zzci.zzck);
                            }
                        }, 30L, TimeUnit.SECONDS);
                        if (Log.isLoggable("MessengerIpcClient", 3)) {
                            new StringBuilder(String.valueOf(zzzVarPoll).length() + 8);
                        }
                        Context context = zztVar.zzcg.zzk;
                        Messenger messenger = zztVar.zzcc;
                        Message messageObtain = Message.obtain();
                        messageObtain.what = zzzVarPoll.what;
                        messageObtain.arg1 = zzzVarPoll.zzck;
                        messageObtain.replyTo = messenger;
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("oneWay", zzzVarPoll.zzu());
                        bundle.putString("pkg", context.getPackageName());
                        bundle.putBundle("data", zzzVarPoll.zzcm);
                        messageObtain.setData(bundle);
                        try {
                            zzy zzyVar = zztVar.zzcd;
                            Messenger messenger2 = zzyVar.zzab;
                            if (messenger2 != null) {
                                messenger2.send(messageObtain);
                            } else {
                                MessengerCompat messengerCompat = zzyVar.zzcj;
                                if (messengerCompat == null) {
                                    throw new IllegalStateException("Both messengers are null");
                                }
                                messengerCompat.send(messageObtain);
                            }
                        } catch (RemoteException e16) {
                            zztVar.zzd(2, e16.getMessage());
                        }
                    }
                }
            }
        });
    }

    @Override // android.content.ServiceConnection
    public final synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Log.isLoggable("MessengerIpcClient", 2);
        if (iBinder == null) {
            zzd(0, "Null service connection");
            return;
        }
        try {
            this.zzcd = new zzy(iBinder);
            this.state = 2;
            zzr();
        } catch (RemoteException e16) {
            zzd(0, e16.getMessage());
        }
    }

    @Override // android.content.ServiceConnection
    public final synchronized void onServiceDisconnected(ComponentName componentName) {
        Log.isLoggable("MessengerIpcClient", 2);
        zzd(2, "Service disconnected");
    }

    public final synchronized void zzd(int i16, String str) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String strValueOf = String.valueOf(str);
            if (strValueOf.length() != 0) {
                "Disconnected: ".concat(strValueOf);
            }
        }
        int i17 = this.state;
        if (i17 == 0) {
            throw new IllegalStateException();
        }
        if (i17 != 1 && i17 != 2) {
            if (i17 == 3) {
                this.state = 4;
                return;
            } else {
                if (i17 == 4) {
                    return;
                }
                int i18 = this.state;
                StringBuilder sb6 = new StringBuilder(26);
                sb6.append("Unknown state: ");
                sb6.append(i18);
                throw new IllegalStateException(sb6.toString());
            }
        }
        Log.isLoggable("MessengerIpcClient", 2);
        this.state = 4;
        ConnectionTracker.getInstance().unbindService(this.zzcg.zzk, this);
        zzaa zzaaVar = new zzaa(i16, str);
        Iterator<zzz<?>> it = this.zzce.iterator();
        while (it.hasNext()) {
            it.next().zzd(zzaaVar);
        }
        this.zzce.clear();
        for (int i19 = 0; i19 < this.zzcf.size(); i19++) {
            this.zzcf.valueAt(i19).zzd(zzaaVar);
        }
        this.zzcf.clear();
    }

    public final synchronized boolean zze(zzz zzzVar) {
        int i16 = this.state;
        if (i16 == 0) {
            this.zzce.add(zzzVar);
            Preconditions.checkState(this.state == 0);
            Log.isLoggable("MessengerIpcClient", 2);
            this.state = 1;
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            if (ConnectionTracker.getInstance().bindService(this.zzcg.zzk, intent, this, 1)) {
                this.zzcg.zzbz.schedule(new Runnable(this) { // from class: com.google.android.gms.iid.zzv
                    private final zzt zzch;

                    {
                        this.zzch = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.zzch.zzt();
                    }
                }, 30L, TimeUnit.SECONDS);
            } else {
                zzd(0, "Unable to bind to service");
            }
            return true;
        }
        if (i16 == 1) {
            this.zzce.add(zzzVar);
            return true;
        }
        if (i16 == 2) {
            this.zzce.add(zzzVar);
            zzr();
            return true;
        }
        if (i16 != 3 && i16 != 4) {
            int i17 = this.state;
            StringBuilder sb6 = new StringBuilder(26);
            sb6.append("Unknown state: ");
            sb6.append(i17);
            throw new IllegalStateException(sb6.toString());
        }
        return false;
    }

    public final synchronized void zzg(int i16) {
        zzz<?> zzzVar = this.zzcf.get(i16);
        if (zzzVar != null) {
            this.zzcf.remove(i16);
            zzzVar.zzd(new zzaa(3, "Timed out waiting for response"));
            zzs();
        }
    }

    public final synchronized void zzs() {
        if (this.state == 2 && this.zzce.isEmpty() && this.zzcf.size() == 0) {
            Log.isLoggable("MessengerIpcClient", 2);
            this.state = 3;
            ConnectionTracker.getInstance().unbindService(this.zzcg.zzk, this);
        }
    }

    public final synchronized void zzt() {
        if (this.state == 1) {
            zzd(1, "Timed out while binding");
        }
    }

    public final boolean zzd(Message message) {
        int i16 = message.arg1;
        Log.isLoggable("MessengerIpcClient", 3);
        synchronized (this) {
            zzz<?> zzzVar = this.zzcf.get(i16);
            if (zzzVar == null) {
                return true;
            }
            this.zzcf.remove(i16);
            zzs();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                zzzVar.zzd(new zzaa(4, "Not supported by GmsCore"));
            } else {
                zzzVar.zzh(data);
            }
            return true;
        }
    }
}
