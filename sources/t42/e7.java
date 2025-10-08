package t42;

import android.view.View;

/* loaded from: classes2.dex */
public final class e7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f360885d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f360886e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e7(c75.s0 s0Var, int i16) {
        super(1);
        this.f360885d = s0Var;
        this.f360886e = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        b52.h observer = (b52.h) obj;
        kotlin.jvm.internal.o.g(observer, "observer");
        y42.l0 l0Var = observer.f12658g;
        View view = observer.f12655d;
        if (l0Var != null && view != null) {
            c75.s0 holder = this.f360885d;
            kotlin.jvm.internal.o.g(holder, "holder");
            y42.u2 u2Var = observer.f12662n;
            if (u2Var != null) {
                u2Var.a(holder, this.f360886e);
            }
        }
        return oh5.f0.f319900a;
    }
}
