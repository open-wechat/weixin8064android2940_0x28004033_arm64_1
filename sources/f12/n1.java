package f12;

/* loaded from: classes12.dex */
public final class n1 extends com.tencent.matrix.lifecycle.h {

    /* renamed from: a */
    public final /* synthetic */ s1 f225547a;

    public n1(s1 s1Var) {
        this.f225547a = s1Var;
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onEnterForeground() {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveDNSParseService", "onEnterForeground: ", null);
        ah0.v.V(new l1(this.f225547a));
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onExitForeground() {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveDNSParseService", "onExitForeground: ", null);
        ah0.v.V(new m1(this.f225547a));
    }
}
