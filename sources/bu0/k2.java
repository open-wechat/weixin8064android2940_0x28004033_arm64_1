package bu0;

import com.tencent.mm.sdk.platformtools.x8;
import wq4.bi;
import wq4.ci;

/* loaded from: classes7.dex */
public class k2 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f17878d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f17879e;

    /* renamed from: f */
    public final j2 f17880f;

    public k2(String str, String str2, j2 j2Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneBizAttrSync", "[BizAttr] NetSceneBizAttrSync (%s)", str);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 1075;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/bizattr/bizattrsync";
        lVar.f66574a = new bi();
        lVar.f66575b = new ci();
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f17879e = oVarA;
        bi biVar = (bi) oVarA.f66620a.f66594a;
        biVar.f395575d = str;
        byte[] bArrH = x8.h(str2 == null ? "" : str2);
        biVar.f395576e = new com.tencent.mm.protobuf.g(bArrH, 0, bArrH.length);
        this.f17880f = j2Var;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f17878d = u0Var;
        return dispatch(sVar, this.f17879e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1075;
    }

    /* JADX WARN: Removed duplicated region for block: B:463:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:590:0x049d  */
    /* JADX WARN: Removed duplicated region for block: B:609:0x04df  */
    /* JADX WARN: Removed duplicated region for block: B:620:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:621:0x0506  */
    /* JADX WARN: Removed duplicated region for block: B:628:0x052b  */
    /* JADX WARN: Removed duplicated region for block: B:652:0x05f7  */
    /* JADX WARN: Removed duplicated region for block: B:655:0x0608  */
    @Override // com.tencent.mm.network.l0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onGYNetEnd(int r24, int r25, int r26, java.lang.String r27, com.tencent.mm.network.v0 r28, byte[] r29) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1703
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bu0.k2.onGYNetEnd(int, int, int, java.lang.String, com.tencent.mm.network.v0, byte[]):void");
    }
}
