package com.tencent.matrix.lifecycle.supervisor;

import android.app.Application;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;

/* loaded from: classes11.dex */
public final class a0 implements ServiceConnection {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Application f34231d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Intent f34232e;

    public a0(Application application, Intent intent) {
        this.f34231d = application;
        this.f34232e = intent;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        com.tencent.matrix.lifecycle.q0.f34198f.a().post(new x(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        d0 d0Var = d0.f34247k;
        if (d0Var.d()) {
            vi.j.b(d0Var.b(), "self disconnected", new Object[0]);
            boolean z16 = SupervisorService.f34218i;
            SupervisorService.f34219m = true;
        }
        com.tencent.matrix.lifecycle.q0.f34198f.a().post(new z(this, componentName));
    }
}
