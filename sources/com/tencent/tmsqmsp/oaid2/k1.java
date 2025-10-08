package com.tencent.tmsqmsp.oaid2;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.tencent.tmsqmsp.oaid2.f;
import com.tencent.tmsqmsp.oaid2.g;

/* loaded from: classes15.dex */
public final class k1 implements ServiceConnection {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f.b f202214d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f202215e;

    public k1(f fVar, f.b bVar) {
        this.f202215e = fVar;
        this.f202214d = bVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this) {
            this.f202215e.f202196d = g.a.a(iBinder);
            f.b bVar = this.f202214d;
            if (bVar != null) {
                bVar.b();
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f202215e.f202196d = null;
    }
}
