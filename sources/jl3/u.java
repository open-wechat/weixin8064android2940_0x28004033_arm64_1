package jl3;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class u implements i75.a {
    @Override // i75.a
    public void a(int i16, int i17) {
        m2.j("DemoOneFragment", "onOverScroll dx: " + i16 + "\uff0cdy: " + i17, null);
    }

    @Override // i75.a
    public void b() {
        m2.j("DemoOneFragment", "onOverStop", null);
    }
}
