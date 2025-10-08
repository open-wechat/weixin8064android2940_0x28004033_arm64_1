package com.tencent.mm.ipcinvoker;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import java.util.HashMap;

/* loaded from: classes6.dex */
public abstract class BaseIPCService extends Service {

    /* renamed from: d */
    public final ue0.b f64325d = new b(this);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) throws Throwable {
        af0.c.b("IPC.BaseIPCService", "onBind(%s), killSelf(%s)", intent, Boolean.FALSE);
        if (intent != null) {
            af0.c.b("MicoMsg.proc.ServiceConnection", "#tagOfServiceIntent: " + intent.getStringExtra("ams_pull_service_proc") + ", caller=" + intent.getStringExtra("ams_pull_service_from") + ", id=" + intent.getIntExtra("ams_pull_service_id", -1), new Object[0]);
        }
        if (j0.f64358b == null) {
            synchronized (j0.class) {
                if (j0.f64358b == null) {
                    j0.f64358b = new j0();
                }
            }
        }
        j0 j0Var = j0.f64358b;
        String strA = y.a();
        j0Var.getClass();
        if (strA != null && strA.length() != 0) {
            ((HashMap) j0Var.f64359a).put(strA, this);
        }
        return this.f64325d;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        af0.c.b("IPC.BaseIPCService", "onUnbind(%s)", intent);
        return super.onUnbind(intent);
    }
}
