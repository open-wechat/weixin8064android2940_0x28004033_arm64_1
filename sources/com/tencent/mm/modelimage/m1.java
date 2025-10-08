package com.tencent.mm.modelimage;

/* loaded from: classes7.dex */
public class m1 implements d30.h0 {

    /* renamed from: a */
    public final /* synthetic */ e0 f66989a;

    /* renamed from: b */
    public final /* synthetic */ dm.g f66990b;

    /* renamed from: c */
    public final /* synthetic */ n1 f66991c;

    public m1(n1 n1Var, e0 e0Var, dm.g gVar) {
        this.f66991c = n1Var;
        this.f66989a = e0Var;
        this.f66990b = gVar;
    }

    @Override // d30.h0
    public void a(long j16, int i16, int i17, int i18, String str) throws Throwable {
        n1 n1Var = this.f66991c;
        r1 r1Var = n1Var.f66997d;
        com.tencent.mm.sdk.platformtools.m2.j(r1Var.f67049d, "cdntra clientid:%s NetSceneUploadMsgImgForCdn ret:[%d,%d]", r1Var.f67068y, Integer.valueOf(i17), Integer.valueOf(i18));
        if (i17 == 0 && i18 == 0) {
            r1 r1Var2 = n1Var.f66997d;
            e0 e0Var = this.f66989a;
            r1Var2.V(e0Var, e0Var.f66879d, j16, i16, this.f66990b, str);
            return;
        }
        r0.c(n1Var.f66997d.f67053h, g73.b.d(i17, i18));
        r0.a(n1Var.f66997d.f67053h);
        r1 r1Var3 = n1Var.f66997d;
        r1Var3.f67051f.onSceneEnd(i17, i18, "", r1Var3);
        q1 q1Var = n1Var.f66997d.B;
        if (q1Var != null) {
            q1Var.a();
        }
    }
}
