package l2;

import android.view.MotionEvent;

/* loaded from: classes12.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f295166d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g0 f295167e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(f0 f0Var, g0 g0Var) {
        super(1);
        this.f295166d = f0Var;
        this.f295167e = g0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MotionEvent motionEvent = (MotionEvent) obj;
        kotlin.jvm.internal.o.g(motionEvent, "motionEvent");
        int actionMasked = motionEvent.getActionMasked();
        g0 g0Var = this.f295167e;
        if (actionMasked == 0) {
            di5.l lVar = g0Var.f295178d;
            if (lVar == null) {
                kotlin.jvm.internal.o.o("onTouchEvent");
                throw null;
            }
            this.f295166d.f295173f = ((Boolean) lVar.invoke(motionEvent)).booleanValue() ? b0.Dispatching : b0.NotDispatching;
        } else {
            di5.l lVar2 = g0Var.f295178d;
            if (lVar2 == null) {
                kotlin.jvm.internal.o.o("onTouchEvent");
                throw null;
            }
            lVar2.invoke(motionEvent);
        }
        return oh5.f0.f319900a;
    }
}
