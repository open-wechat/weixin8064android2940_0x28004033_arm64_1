package wk2;

import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class h5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u5 f392908d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f392909e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f392910f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h5(u5 u5Var, float f16, float f17) {
        super(0);
        this.f392908d = u5Var;
        this.f392909e = f16;
        this.f392910f = f17;
    }

    @Override // di5.a
    public Object invoke() {
        u5 u5Var = this.f392908d;
        ViewGroup.LayoutParams layoutParams = u5Var.i().getLayoutParams();
        layoutParams.width = (int) this.f392909e;
        layoutParams.height = (int) this.f392910f;
        u5Var.i().setLayoutParams(layoutParams);
        u5Var.i().setVisibility(0);
        return oh5.f0.f319900a;
    }
}
