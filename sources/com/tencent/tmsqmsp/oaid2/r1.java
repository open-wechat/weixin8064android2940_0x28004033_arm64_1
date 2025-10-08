package com.tencent.tmsqmsp.oaid2;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.tencent.tmsqmsp.oaid2.n;

/* loaded from: classes15.dex */
public final class r1 implements ServiceConnection {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f202267d;

    public r1(q qVar) {
        this.f202267d = qVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        t0.c("HSDID did service binded");
        n nVarA = n.a.a(iBinder);
        q qVar = this.f202267d;
        qVar.f202255c = nVarA;
        qVar.a(true);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f202267d.a(false);
    }
}
