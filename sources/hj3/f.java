package hj3;

import android.graphics.Matrix;
import android.view.MotionEvent;

/* loaded from: classes10.dex */
public final class f extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ h f262165d;

    /* renamed from: e */
    public final /* synthetic */ MotionEvent f262166e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar, MotionEvent motionEvent) {
        super(2);
        this.f262165d = hVar;
        this.f262166e = motionEvent;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        kj3.f fVar;
        Matrix m16 = (Matrix) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        kotlin.jvm.internal.o.g(m16, "m");
        h hVar = this.f262165d;
        hVar.f262188u.set(m16);
        hVar.e();
        if (zBooleanValue && (fVar = hVar.f262185r) != null) {
            fVar.a(hVar, this.f262166e);
        }
        return oh5.f0.f319900a;
    }
}
