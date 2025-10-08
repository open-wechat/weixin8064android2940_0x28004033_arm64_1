package com.tencent.mapsdk.internal;

import android.os.Handler;
import com.tencent.mapsdk.vector.VectorMap;
import com.tencent.tencentmap.mapsdk.maps.model.CameraPosition;

/* loaded from: classes11.dex */
public final class tm implements ba {

    /* renamed from: a, reason: collision with root package name */
    private final tr f33569a;

    public tm(tr trVar) {
        this.f33569a = trVar;
    }

    @Override // com.tencent.mapsdk.internal.ba
    public final void a(v vVar) {
        tr trVar = this.f33569a;
        if (trVar == null) {
            return;
        }
        if (vVar != null) {
            trVar.a(((VectorMap) trVar.e_).f33928o.f31961w.a());
        }
        tr trVar2 = this.f33569a;
        Handler handler = trVar2.f33625x;
        if (handler == null || !handler.getLooper().getThread().isAlive()) {
            return;
        }
        CameraPosition cameraPositionA = trVar2.a();
        CameraPosition cameraPosition = trVar2.f33626y;
        if (cameraPosition == null || !cameraPosition.equals(cameraPositionA)) {
            trVar2.f33625x.sendEmptyMessage(0);
            trVar2.f33626y = cameraPositionA;
        }
    }
}
