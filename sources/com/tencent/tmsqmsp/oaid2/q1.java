package com.tencent.tmsqmsp.oaid2;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.tencent.tmsqmsp.oaid2.o0;

/* loaded from: classes11.dex */
public final class q1 implements ServiceConnection {

    /* renamed from: d */
    public final /* synthetic */ p0 f202258d;

    public q1(p0 p0Var) {
        this.f202258d = p0Var;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f202258d.f202247a = o0.a.a(iBinder);
        synchronized (this.f202258d.f202250d) {
            this.f202258d.f202250d.notify();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f202258d.f202247a = null;
    }
}
