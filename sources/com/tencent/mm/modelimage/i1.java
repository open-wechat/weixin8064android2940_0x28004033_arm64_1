package com.tencent.mm.modelimage;

/* loaded from: classes7.dex */
public class i1 implements d30.h0 {

    /* renamed from: a */
    public final /* synthetic */ e0 f66945a;

    /* renamed from: b */
    public final /* synthetic */ dm.g f66946b;

    /* renamed from: c */
    public final /* synthetic */ j1 f66947c;

    public i1(j1 j1Var, e0 e0Var, dm.g gVar) {
        this.f66947c = j1Var;
        this.f66945a = e0Var;
        this.f66946b = gVar;
    }

    @Override // d30.h0
    public void a(long j16, int i16, int i17, int i18, String str) throws Throwable {
        j1 j1Var = this.f66947c;
        r1 r1Var = j1Var.f66952a;
        com.tencent.mm.sdk.platformtools.m2.j(r1Var.f67049d, "cdntra clientid:%s NetSceneUploadMsgImgForCdn ret:[%d,%d]", r1Var.f67068y, Integer.valueOf(i17), Integer.valueOf(i18));
        if (i17 == 0 && i18 == 0) {
            r1 r1Var2 = j1Var.f66952a;
            e0 e0Var = this.f66945a;
            r1Var2.V(e0Var, e0Var.f66879d, j16, i16, this.f66946b, str);
            return;
        }
        r0.c(j1Var.f66952a.f67053h, g73.b.d(i17, i18));
        r0.a(j1Var.f66952a.f67053h);
        r1 r1Var3 = j1Var.f66952a;
        r1Var3.f67051f.onSceneEnd(i17, i18, "", r1Var3);
        q1 q1Var = j1Var.f66952a.B;
        if (q1Var != null) {
            q1Var.a();
        }
    }
}
