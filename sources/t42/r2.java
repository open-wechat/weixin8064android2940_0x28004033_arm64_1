package t42;

import android.view.View;

/* loaded from: classes2.dex */
public final class r2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f361196d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r2(c75.s0 s0Var) {
        super(1);
        this.f361196d = s0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View view;
        b52.h observer = (b52.h) obj;
        kotlin.jvm.internal.o.g(observer, "observer");
        if (observer.f12661m == 39) {
            u2 u2Var = observer instanceof u2 ? (u2) observer : null;
            if (u2Var != null && (view = u2Var.f12655d) != null) {
                view.post(new q2(observer, this.f361196d));
            }
        }
        return oh5.f0.f319900a;
    }
}
