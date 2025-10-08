package com.tencent.tmsqmsp.oaid2;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.tencent.tmsqmsp.oaid2.y;

/* loaded from: classes15.dex */
public final class z1 implements ServiceConnection {

    /* renamed from: d, reason: collision with root package name */
    public final a0 f202307d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f202308e;

    public z1(z zVar, a0 a0Var) {
        this.f202308e = zVar;
        this.f202307d = a0Var;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this) {
            this.f202308e.f202306d = y.a.a(iBinder);
            c.a(new b0(this.f202308e.f202306d, this.f202307d));
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        z zVar = this.f202308e;
        zVar.f202306d = null;
        zVar.f202306d = null;
    }
}
