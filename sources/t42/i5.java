package t42;

import android.content.Context;
import android.view.View;
import wq4.rv1;

/* loaded from: classes2.dex */
public final class i5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ View f360986d;

    /* renamed from: e */
    public final /* synthetic */ rv1 f360987e;

    /* renamed from: f */
    public final /* synthetic */ String f360988f;

    /* renamed from: g */
    public final /* synthetic */ v5 f360989g;

    /* renamed from: h */
    public final /* synthetic */ y42.l0 f360990h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i5(View view, rv1 rv1Var, String str, v5 v5Var, y42.l0 l0Var) {
        super(0);
        this.f360986d = view;
        this.f360987e = rv1Var;
        this.f360988f = str;
        this.f360989g = v5Var;
        this.f360990h = l0Var;
    }

    @Override // di5.a
    public Object invoke() {
        rv1 rv1Var = this.f360987e;
        String str = this.f360988f;
        v5 v5Var = this.f360989g;
        y42.l0 l0Var = this.f360990h;
        Context context = this.f360986d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        v5.S(rv1Var, str, v5Var, l0Var, context, 2, this.f360986d);
        return oh5.f0.f319900a;
    }
}
