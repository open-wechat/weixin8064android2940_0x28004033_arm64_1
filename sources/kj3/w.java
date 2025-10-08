package kj3;

import android.graphics.Matrix;
import android.view.MotionEvent;
import oh5.f0;

/* loaded from: classes10.dex */
public final class w extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ x f290681d;

    /* renamed from: e */
    public final /* synthetic */ MotionEvent f290682e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(x xVar, MotionEvent motionEvent) {
        super(2);
        this.f290681d = xVar;
        this.f290682e = motionEvent;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        Matrix m16 = (Matrix) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        kotlin.jvm.internal.o.g(m16, "m");
        x xVar = this.f290681d;
        if (xVar.f290690n) {
            xVar.getTouchTracker().h(m16);
            y yVar = xVar.f290689m;
            if (yVar != null) {
                yVar.q(xVar.getTouchTracker().f270595g);
            }
            xVar.postInvalidate();
            if (zBooleanValue) {
                ik3.e touchTracker = xVar.getTouchTracker();
                MotionEvent motionEvent = this.f290682e;
                touchTracker.a(motionEvent);
                xVar.bringToFront();
                f fVar = xVar.f290684e;
                if (fVar != null) {
                    fVar.a(xVar, motionEvent);
                }
            }
        }
        return f0.f319900a;
    }
}
