package kj3;

import android.graphics.Matrix;
import android.view.MotionEvent;
import oh5.f0;

/* loaded from: classes10.dex */
public final class k extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f290639d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MotionEvent f290640e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, MotionEvent motionEvent) {
        super(2);
        this.f290639d = lVar;
        this.f290640e = motionEvent;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        Matrix m16 = (Matrix) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        kotlin.jvm.internal.o.g(m16, "m");
        l lVar = this.f290639d;
        lVar.getTouchTracker().h(m16);
        lVar.postInvalidate();
        if (zBooleanValue) {
            ik3.e touchTracker = lVar.getTouchTracker();
            MotionEvent motionEvent = this.f290640e;
            touchTracker.a(motionEvent);
            lVar.bringToFront();
            f fVar = lVar.f290643t;
            if (fVar != null) {
                fVar.a(lVar, motionEvent);
            }
        }
        return f0.f319900a;
    }
}
