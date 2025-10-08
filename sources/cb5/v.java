package cb5;

import android.view.MotionEvent;

/* loaded from: classes14.dex */
public final class v extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ f0 f21993d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(f0 f0Var) {
        super(1);
        this.f21993d = f0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MotionEvent e16 = (MotionEvent) obj;
        kotlin.jvm.internal.o.g(e16, "e");
        this.f21993d.f21906d = new wa5.l(wa5.m.a(e16.getX(), e16.getY()));
        return Boolean.TRUE;
    }
}
