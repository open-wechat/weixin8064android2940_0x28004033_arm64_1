package fi2;

import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class s0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f229582d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t0 f229583e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(int i16, t0 t0Var) {
        super(0);
        this.f229582d = i16;
        this.f229583e = t0Var;
    }

    @Override // di5.a
    public Object invoke() {
        ea.i iVarK;
        StringBuilder sb6 = new StringBuilder("onThemeTagChange position: ");
        int i16 = this.f229582d;
        sb6.append(i16);
        sb6.append(" tabLayout: ");
        t0 t0Var = this.f229583e;
        sb6.append(t0Var.f229589c);
        sb6.append(' ');
        m2.j("Finder.ThemeTagListWidget", sb6.toString(), null);
        TabLayout tabLayout = t0Var.f229589c;
        if (tabLayout != null && (iVarK = tabLayout.k(i16)) != null && !iVarK.a()) {
            iVarK.b();
        }
        return oh5.f0.f319900a;
    }
}
