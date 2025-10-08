package l2;

import android.view.MotionEvent;

/* loaded from: classes12.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f295170d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(g0 g0Var) {
        super(1);
        this.f295170d = g0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MotionEvent motionEvent = (MotionEvent) obj;
        kotlin.jvm.internal.o.g(motionEvent, "motionEvent");
        di5.l lVar = this.f295170d.f295178d;
        if (lVar != null) {
            lVar.invoke(motionEvent);
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("onTouchEvent");
        throw null;
    }
}
