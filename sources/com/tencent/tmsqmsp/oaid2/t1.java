package com.tencent.tmsqmsp.oaid2;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.tencent.tmsqmsp.oaid2.q0;
import com.tencent.tmsqmsp.oaid2.r0;

/* loaded from: classes15.dex */
public final class t1 implements ServiceConnection {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f202282d;

    public t1(r0 r0Var) {
        this.f202282d = r0Var;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this) {
            this.f202282d.f202266d = q0.a.a(iBinder);
            r0 r0Var = this.f202282d;
            r0.b bVar = r0Var.f202263a;
            if (bVar != null) {
                bVar.a(r0Var);
            }
            t0.b(r0.f202262f + " Service onServiceConnected");
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f202282d.f202266d = null;
        t0.b(r0.f202262f + " Service onServiceDisconnected");
    }
}
