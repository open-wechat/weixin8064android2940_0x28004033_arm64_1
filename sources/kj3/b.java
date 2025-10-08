package kj3;

import android.graphics.Matrix;
import android.view.MotionEvent;
import oh5.f0;

/* loaded from: classes10.dex */
public final class b extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f290597d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MotionEvent f290598e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, MotionEvent motionEvent) {
        super(2);
        this.f290597d = cVar;
        this.f290598e = motionEvent;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        Matrix m16 = (Matrix) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        kotlin.jvm.internal.o.g(m16, "m");
        c cVar = this.f290597d;
        cVar.getTouchTracker().h(m16);
        cVar.postInvalidate();
        if (zBooleanValue) {
            ik3.e touchTracker = cVar.getTouchTracker();
            MotionEvent motionEvent = this.f290598e;
            touchTracker.a(motionEvent);
            cVar.bringToFront();
            f fVar = cVar.f290600e;
            if (fVar != null) {
                fVar.a(cVar, motionEvent);
            }
            if (!cVar.getTouchMoved()) {
                cVar.performClick();
            }
        }
        return f0.f319900a;
    }
}
