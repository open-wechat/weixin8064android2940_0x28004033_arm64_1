package cj2;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class o0 extends b {

    /* renamed from: g */
    public final /* synthetic */ i1 f24157g;

    public o0(i1 i1Var) {
        this.f24157g = i1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        i1 i1Var = this.f24157g;
        m2.j(i1Var.f24096c, "outSideDelayRunnable run... isInFinder=" + i1Var.f24097d, null);
        i1 i1Var2 = this.f24157g;
        i1.r(i1Var2, i1Var2.h(), null, new n0(i1Var), 2, null);
    }
}
