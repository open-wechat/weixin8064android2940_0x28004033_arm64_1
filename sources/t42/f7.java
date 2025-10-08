package t42;

import android.view.View;

/* loaded from: classes2.dex */
public final class f7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f360924d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f360925e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(int i16, c75.s0 s0Var) {
        super(1);
        this.f360924d = i16;
        this.f360925e = s0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View view;
        b52.h observer = (b52.h) obj;
        kotlin.jvm.internal.o.g(observer, "observer");
        y42.l0 l0Var = observer.f12658g;
        if (l0Var != null && (view = observer.f12655d) != null && l0Var.B == 1) {
            int i16 = l0Var.E;
            int i17 = this.f360924d;
            if (i17 < i16 || i17 >= l0Var.F) {
                b52.k.b(observer, this.f360925e, view, l0Var, false, null, 16, null);
            } else {
                b52.k.a(observer, this.f360925e, view, l0Var, false, null, 16, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
