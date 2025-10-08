package t42;

import android.view.View;

/* loaded from: classes2.dex */
public final class s6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f361232d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g42.f f361233e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s6(c75.s0 s0Var, g42.f fVar) {
        super(1);
        this.f361232d = s0Var;
        this.f361233e = fVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        b52.h observer = (b52.h) obj;
        kotlin.jvm.internal.o.g(observer, "observer");
        y42.l0 l0Var = observer.f12658g;
        View view = observer.f12655d;
        if (l0Var != null && view != null) {
            observer.x(this.f361232d, view, l0Var, this.f361233e);
        }
        return oh5.f0.f319900a;
    }
}
