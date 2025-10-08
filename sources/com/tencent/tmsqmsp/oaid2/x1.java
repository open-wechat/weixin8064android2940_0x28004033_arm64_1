package com.tencent.tmsqmsp.oaid2;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.tencent.tmsqmsp.oaid2.v;
import com.tencent.tmsqmsp.oaid2.x;

/* loaded from: classes15.dex */
public final class x1 implements ServiceConnection {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f202300d;

    public x1(x xVar) {
        this.f202300d = xVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this) {
            this.f202300d.f202297b = v.a.a(iBinder);
            x xVar = this.f202300d;
            x.b bVar = xVar.f202299d;
            if (bVar != null) {
                bVar.a(xVar);
            }
            this.f202300d.b("Service onServiceConnected");
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        x xVar = this.f202300d;
        xVar.f202297b = null;
        xVar.b("Service onServiceDisconnected");
    }
}
