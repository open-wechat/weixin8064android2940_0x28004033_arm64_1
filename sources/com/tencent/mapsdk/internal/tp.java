package com.tencent.mapsdk.internal;

import android.graphics.PointF;
import android.view.MotionEvent;
import com.tencent.mapsdk.vector.VectorMap;
import com.tencent.tencentmap.mapsdk.maps.model.CameraPosition;
import com.tencent.tencentmap.mapsdk.maps.model.TencentMapGestureListener;
import com.tencent.tencentmap.mapsdk.maps.model.TencentMapGestureListenerList;

/* loaded from: classes11.dex */
public final class tp implements fb {

    /* renamed from: a, reason: collision with root package name */
    private tr f33572a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f33573b = false;

    public tp(tr trVar) {
        this.f33572a = trVar;
    }

    @Override // com.tencent.mapsdk.internal.fb
    public final void a() {
    }

    @Override // com.tencent.mapsdk.internal.fb
    public final boolean b() {
        return false;
    }

    @Override // com.tencent.mapsdk.internal.fb
    public final boolean c() {
        return false;
    }

    @Override // com.tencent.mapsdk.internal.fb
    public final boolean d() {
        return false;
    }

    @Override // com.tencent.mapsdk.internal.fb
    public final boolean e(float f16, float f17) {
        return false;
    }

    @Override // com.tencent.mapsdk.internal.fb
    public final boolean f(float f16, float f17) {
        return false;
    }

    @Override // com.tencent.mapsdk.internal.fb
    public final boolean g(float f16, float f17) {
        return false;
    }

    @Override // com.tencent.mapsdk.internal.fb
    public final boolean h(float f16, float f17) {
        tr trVar = this.f33572a;
        if (trVar == null || !trVar.f33682al) {
            return false;
        }
        trVar.f33688ar++;
        TencentMapGestureListenerList tencentMapGestureListenerList = trVar.f33681ak;
        if (tencentMapGestureListenerList != null) {
            return tencentMapGestureListenerList.onDown(f16, f17);
        }
        return false;
    }

    @Override // com.tencent.mapsdk.internal.fb
    public final boolean i(float f16, float f17) {
        int i16;
        tr trVar = this.f33572a;
        if (trVar == null || !trVar.f33682al) {
            return false;
        }
        int i17 = trVar.f33688ar;
        if (i17 > 0) {
            i16 = i17 - 1;
            trVar.f33688ar = i16;
        } else {
            i16 = 0;
        }
        trVar.f33688ar = i16;
        e();
        if (this.f33572a.f33687aq && this.f33572a.f33686ap) {
            tr trVar2 = this.f33572a;
            if (trVar2.f33688ar == 0) {
                CameraPosition cameraPositionA = trVar2.a();
                if (cameraPositionA == null) {
                    return false;
                }
                this.f33572a.f33687aq = false;
                this.f33572a.onCameraChangeFinished(cameraPositionA);
            }
        }
        TencentMapGestureListenerList tencentMapGestureListenerList = this.f33572a.f33681ak;
        if (tencentMapGestureListenerList != null) {
            return tencentMapGestureListenerList.onUp(f16, f17);
        }
        return false;
    }

    @Override // com.tencent.mapsdk.internal.fb
    public final boolean j(float f16, float f17) {
        return false;
    }

    private void e() {
        tr trVar = this.f33572a;
        if (trVar.f33681ak == null || !this.f33573b) {
            return;
        }
        this.f33572a.f33681ak.onTwoFingerMoveAgainst(TencentMapGestureListener.TwoFingerMoveAgainstStatus.END, trVar.a());
        this.f33573b = false;
    }

    @Override // com.tencent.mapsdk.internal.fb
    public final boolean a(float f16, float f17) {
        boolean z16;
        TencentMapGestureListenerList tencentMapGestureListenerList;
        tr trVar = this.f33572a;
        if (trVar != null && (z16 = trVar.f33682al) && (tencentMapGestureListenerList = trVar.f33681ak) != null && z16) {
            return tencentMapGestureListenerList.onDoubleTap(f16, f17);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0121 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[LOOP:0: B:61:0x00da->B:99:?, LOOP_END, SYNTHETIC] */
    @Override // com.tencent.mapsdk.internal.fb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean b(float r14, float r15) {
        /*
            Method dump skipped, instructions count: 335
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.tp.b(float, float):boolean");
    }

    @Override // com.tencent.mapsdk.internal.fb
    public final boolean c(float f16, float f17) {
        TencentMapGestureListenerList tencentMapGestureListenerList;
        tr trVar = this.f33572a;
        if (trVar == null || !trVar.f33682al || (tencentMapGestureListenerList = trVar.f33681ak) == null) {
            return false;
        }
        return tencentMapGestureListenerList.onFling(f16, f17);
    }

    @Override // com.tencent.mapsdk.internal.fb
    public final boolean d(float f16, float f17) {
        av avVarD;
        tr trVar = this.f33572a;
        if (trVar == null || !trVar.f33682al) {
            return false;
        }
        if (trVar.f33619r != null && (avVarD = trVar.d(f16, f17)) != null) {
            trVar.f33619r.a(avVarD.getId());
            trVar.a(avVarD, true);
        } else if (trVar.f33621t != null && trVar.f33682al) {
            trVar.f33621t.onMapLongClick(kr.a(((VectorMap) trVar.e_).getProjection().a(new fu(f16, f17))));
        }
        TencentMapGestureListenerList tencentMapGestureListenerList = this.f33572a.f33681ak;
        if (tencentMapGestureListenerList != null) {
            return tencentMapGestureListenerList.onLongPress(f16, f17);
        }
        return false;
    }

    @Override // com.tencent.mapsdk.internal.fb
    public final boolean a(MotionEvent motionEvent, float f16, float f17) {
        tr trVar = this.f33572a;
        if (trVar == null || !trVar.f33682al) {
            return false;
        }
        if (motionEvent != null && motionEvent.getPointerCount() > 1) {
            e();
        }
        TencentMapGestureListenerList tencentMapGestureListenerList = this.f33572a.f33681ak;
        if (tencentMapGestureListenerList != null) {
            return tencentMapGestureListenerList.onScroll(f16, f17);
        }
        return false;
    }

    @Override // com.tencent.mapsdk.internal.fb
    public final boolean a(float f16) {
        tr trVar = this.f33572a;
        if (trVar == null || !trVar.f33682al) {
            return false;
        }
        e();
        return false;
    }

    @Override // com.tencent.mapsdk.internal.fb
    public final boolean a(PointF pointF, PointF pointF2, float f16) {
        tr trVar = this.f33572a;
        if (trVar == null || !trVar.f33682al) {
            return false;
        }
        e();
        return false;
    }

    @Override // com.tencent.mapsdk.internal.fb
    public final boolean a(PointF pointF, PointF pointF2, double d16, double d17) {
        tr trVar = this.f33572a;
        if (trVar == null || !trVar.f33682al || trVar.f33681ak == null) {
            return false;
        }
        CameraPosition cameraPositionA = trVar.a();
        if (!this.f33573b) {
            this.f33572a.f33681ak.onTwoFingerMoveAgainst(TencentMapGestureListener.TwoFingerMoveAgainstStatus.START, cameraPositionA);
            this.f33573b = true;
        } else {
            this.f33572a.f33681ak.onTwoFingerMoveAgainst(TencentMapGestureListener.TwoFingerMoveAgainstStatus.RUNNING, cameraPositionA);
        }
        return false;
    }

    @Override // com.tencent.mapsdk.internal.fb
    public final boolean b(float f16) {
        tr trVar = this.f33572a;
        if (trVar == null || !trVar.f33682al) {
            return false;
        }
        e();
        return false;
    }
}
