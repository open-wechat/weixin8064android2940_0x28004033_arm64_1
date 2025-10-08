package com.tencent.mm.app;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.tencent.mm.booter.CoreService;

/* loaded from: classes9.dex */
public class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public int f50780d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e0 f50781e;

    public g0(e0 e0Var) {
        this.f50781e = e0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        e0 e0Var = this.f50781e;
        try {
            e0Var.f50711d.lock();
            IBinder iBinder = e0Var.f50713f;
            boolean z16 = iBinder != null && iBinder.isBinderAlive();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreServiceConnection", "mZombieWaker run serviceBinder: %s, binderAlive: %b", e0Var.f50713f, Boolean.valueOf(z16));
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CoreServiceConnection", "mZombieWaker run binderAlive return directly.", null);
                return;
            }
            e0Var.f50711d.unlock();
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CoreServiceConnection", String.format("CoreService started but not responding, possibly zombie. Use step %d to restart CoreService.", Integer.valueOf(this.f50780d)), null);
            if (this.f50780d == 1) {
                int iB = e0.b(e0.f50708o);
                if (iB != -1) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreServiceConnection", String.format("Push Process %d killed.", Integer.valueOf(iB)), null);
                    com.tencent.mm.sdk.platformtools.m2.b();
                    e0.d(iB);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreServiceConnection", "Push Process not found.", null);
                }
            }
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            Intent intent = new Intent(context, (Class<?>) CoreService.class);
            try {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreServiceConnection", "unbinding CoreService...", null);
                context.unbindService(e0Var);
                boolean z17 = ht4.b1.f264818a;
            } catch (Exception unused) {
                boolean z18 = ht4.b1.f264818a;
                if (!ht4.b1.f264819b) {
                    try {
                        if (com.tencent.mm.booter.o.d()) {
                            context.bindService(intent, e0Var, 1);
                        } else {
                            context.stopService(intent);
                            context.bindService(intent, e0Var, 1);
                            context.startService(intent);
                        }
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CoreServiceConnection", "CoreServiceConnection mZombieWaker Exception:%s", e16.getMessage());
                    }
                }
            } catch (Throwable th6) {
                boolean z19 = ht4.b1.f264818a;
                if (ht4.b1.f264819b) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CoreServiceConnection", "CoreServiceConnection, disable push", null);
                } else {
                    try {
                        if (com.tencent.mm.booter.o.d()) {
                            context.bindService(intent, e0Var, 1);
                        } else {
                            context.stopService(intent);
                            context.bindService(intent, e0Var, 1);
                            context.startService(intent);
                        }
                    } catch (Exception e17) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CoreServiceConnection", "CoreServiceConnection mZombieWaker Exception:%s", e17.getMessage());
                    }
                }
                throw th6;
            }
            if (ht4.b1.f264819b) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CoreServiceConnection", "CoreServiceConnection, disable push", null);
            } else {
                try {
                    if (com.tencent.mm.booter.o.d()) {
                        context.bindService(intent, e0Var, 1);
                    } else {
                        context.stopService(intent);
                        context.bindService(intent, e0Var, 1);
                        context.startService(intent);
                    }
                } catch (Exception e18) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CoreServiceConnection", "CoreServiceConnection mZombieWaker Exception:%s", e18.getMessage());
                }
            }
            int i16 = this.f50780d;
            if (i16 == 1) {
                this.f50780d = 0;
            } else {
                this.f50780d = i16 + 1;
            }
            com.tencent.mm.sdk.platformtools.x3.i(this, e0.c(true));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreServiceConnection", String.format("ZombieWaker posted again with step %d", Integer.valueOf(this.f50780d)), null);
        } finally {
            e0Var.f50711d.unlock();
        }
    }
}
