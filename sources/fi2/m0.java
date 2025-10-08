package fi2;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f229553d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p0 f229554e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(kotlin.jvm.internal.f0 f0Var, p0 p0Var) {
        super(0);
        this.f229553d = f0Var;
        this.f229554e = p0Var;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("addThemeFragment defaultIndex ");
        kotlin.jvm.internal.f0 f0Var = this.f229553d;
        sb6.append(f0Var.f292775d);
        m2.j("Finder.ThemeLivingViewPagerConvert", sb6.toString(), null);
        this.f229554e.f229573j.onPageSelected(f0Var.f292775d);
        return oh5.f0.f319900a;
    }
}
