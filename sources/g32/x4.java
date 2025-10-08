package g32;

import java.util.LinkedList;
import java.util.List;
import wq4.al2;
import wq4.kd;
import wq4.rq0;
import wq4.uo0;
import wq4.xo0;

/* loaded from: classes.dex */
public final class x4 extends qp2.u {

    /* renamed from: g */
    public final String f235794g;

    /* renamed from: h */
    public final com.tencent.mm.modelbase.o f235795h;

    /* renamed from: i */
    public com.tencent.mm.modelbase.u0 f235796i;

    public /* synthetic */ x4(int i16, List list, long j16, int i17, String str, String str2, wq4.d3 d3Var, al2 al2Var, int i18, kotlin.jvm.internal.i iVar) {
        this(i16, list, j16, i17, str, str2, (i18 & 64) != 0 ? wq4.d3.AdFeedbackBusinessType_AdComment : d3Var, (i18 & 128) != 0 ? null : al2Var);
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f235794g, "NetSceneFinderAdFeedback onGYNetEnd " + i17 + ' ' + i18 + ' ' + str + ' ', null);
        com.tencent.mm.modelbase.u0 u0Var = this.f235796i;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235796i = u0Var;
        com.tencent.mm.sdk.platformtools.m2.j(this.f235794g, "NetSceneFinderAdFeedback doScene", null);
        return dispatch(sVar, this.f235795h, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 8432;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x4(int i16, List reasonIdList, long j16, int i17, String reportExtraData, String bypassData, wq4.d3 businessType, al2 al2Var) {
        super(null, 1, null);
        kotlin.jvm.internal.o.g(reasonIdList, "reasonIdList");
        kotlin.jvm.internal.o.g(reportExtraData, "reportExtraData");
        kotlin.jvm.internal.o.g(bypassData, "bypassData");
        kotlin.jvm.internal.o.g(businessType, "businessType");
        this.f235794g = "Finder.NetSceneFinderAdFeedback";
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 8432;
        xo0 xo0Var = new xo0();
        xo0Var.set(2, new LinkedList(reasonIdList));
        xo0Var.set(3, reportExtraData);
        xo0Var.set(4, bypassData);
        i4 i4Var = i4.f235504a;
        xo0Var.set(1, i4Var.b(8432, al2Var));
        xo0Var.set(5, Integer.valueOf(i16));
        xo0Var.set(6, Integer.valueOf(businessType.f397012d));
        i4Var.h((rq0) xo0Var.getCustom(1), ph5.b0.c(new oh5.l(Integer.valueOf(i17), Long.valueOf(j16))), null);
        lVar.f66574a = xo0Var;
        uo0 uo0Var = new uo0();
        uo0Var.set(0, new kd());
        lVar.f66575b = uo0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderadfeedback";
        this.f235795h = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderAdFeedback", "NetSceneFinderAdFeedback adFeedbackType=" + i16 + ", reasonList=[" + ph5.n0.e0(reasonIdList, null, null, null, 0, null, w4.f235779d, 31, null) + ']', null);
    }
}
