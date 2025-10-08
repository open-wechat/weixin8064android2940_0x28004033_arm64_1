package cb5;

import android.view.MotionEvent;

/* loaded from: classes14.dex */
public final class x extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ bb5.g f21997d;

    /* renamed from: e */
    public final /* synthetic */ f0 f21998e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(bb5.g gVar, f0 f0Var) {
        super(1);
        this.f21997d = gVar;
        this.f21998e = f0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MotionEvent e16 = (MotionEvent) obj;
        kotlin.jvm.internal.o.g(e16, "e");
        bb5.g gVar = this.f21997d;
        if (gVar.b(8)) {
            f0 f0Var = this.f21998e;
            if (!f0Var.f21907e && !f0Var.f21904b) {
                f0Var.f21905c = true;
                kotlinx.coroutines.l.d(f0Var.f21910h, null, null, new w(gVar, gVar.f14109c.i(wa5.m.a(e16.getX(), e16.getY())), null), 3, null);
            }
        }
        return Boolean.TRUE;
    }
}
