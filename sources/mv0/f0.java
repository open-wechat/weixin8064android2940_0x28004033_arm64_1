package mv0;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o1;
import com.tencent.mm.modelbase.p1;
import com.tencent.mm.modelbase.r1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import rg0.j1;
import wq4.rb0;
import wq4.sb0;
import wq4.vr4;

/* loaded from: classes8.dex */
public class f0 extends n1 implements com.tencent.mm.network.l0, dx.o, r1 {

    /* renamed from: d */
    public u0 f307223d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.o f307224e;

    /* renamed from: f */
    public final int f307225f;

    /* renamed from: g */
    public final int f307226g;

    /* renamed from: h */
    public int f307227h = 0;

    public f0(int i16, int i17) {
        this.f307225f = i16;
        this.f307226g = i17;
        i0 i0VarG0 = r0.fa().G0(i16, i17);
        if (i0VarG0 == null) {
            m2.e("MicroMsg.NetSceneDownloadPackage", "doScene get info null, id:" + i16, null);
            return;
        }
        i0VarG0.f307248f = 3;
        i0VarG0.f307254l = 64;
        r0.fa().d1(i0VarG0);
        if (i17 == 5) {
            w6.h(j1.u().h() + "brand_i18n.apk");
            return;
        }
        j0 j0VarFa = r0.fa();
        StringBuilder sb6 = new StringBuilder();
        j0VarFa.getClass();
        sb6.append(gs1.a.a());
        sb6.append(j0VarFa.t0(i16, i17));
        w6.h(sb6.toString());
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f307223d = u0Var;
        j0 j0VarFa = r0.fa();
        int i16 = this.f307225f;
        int i17 = this.f307226g;
        i0 i0VarG0 = j0VarFa.G0(i16, i17);
        if (i0VarG0 == null) {
            m2.e("MicroMsg.NetSceneDownloadPackage", "doScene get Theme failed id:" + i16 + " type:" + i17, null);
            return -1;
        }
        if (i0VarG0.f307248f != 3) {
            m2.e("MicroMsg.NetSceneDownloadPackage", "doScene get Theme stat failed id:" + i16 + " stat:" + i0VarG0.f307248f, null);
            return -1;
        }
        if (i0VarG0.f307246d <= 0) {
            m2.e("MicroMsg.NetSceneDownloadPackage", "doScene Theme size err id:" + i16 + " size:" + i0VarG0.f307246d, null);
            return -1;
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new rb0();
        lVar.f66575b = new sb0();
        lVar.f66576c = "/cgi-bin/micromsg-bin/downloadpackage";
        lVar.f66577d = 160;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f307224e = oVarA;
        rb0 rb0Var = (rb0) oVarA.f66620a.f66594a;
        vr4 vr4Var = new vr4();
        vr4Var.f412768d = i0VarG0.f307243a;
        vr4Var.f412769e = i0VarG0.f307244b;
        rb0Var.f408932d = vr4Var;
        rb0Var.f408933e = this.f307227h;
        rb0Var.f408934f = 65536;
        rb0Var.f408935g = i17;
        return dispatch(sVar, this.f307224e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 160;
    }

    /* JADX WARN: Removed duplicated region for block: B:296:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:308:? A[RETURN, SYNTHETIC] */
    @Override // com.tencent.mm.network.l0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onGYNetEnd(int r28, int r29, int r30, java.lang.String r31, com.tencent.mm.network.v0 r32, byte[] r33) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1210
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: mv0.f0.onGYNetEnd(int, int, int, java.lang.String, com.tencent.mm.network.v0, byte[]):void");
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 50;
    }

    @Override // com.tencent.mm.modelbase.n1
    public p1 securityVerificationChecked(v0 v0Var) {
        int i16;
        int i17;
        rb0 rb0Var = (rb0) ((com.tencent.mm.modelbase.o) v0Var).f66620a.f66594a;
        j0 j0VarFa = r0.fa();
        int i18 = this.f307226g;
        int i19 = this.f307225f;
        i0 i0VarG0 = j0VarFa.G0(i19, i18);
        p1 p1Var = p1.EFailed;
        if (i0VarG0 == null) {
            m2.e("MicroMsg.NetSceneDownloadPackage", "securityVerificationChecked get Theme failed id:" + i19, null);
            return p1Var;
        }
        if (rb0Var.f408932d.f412768d == i19 && (i16 = rb0Var.f408933e) == this.f307227h && i16 < (i17 = i0VarG0.f307246d) && rb0Var.f408934f == 65536 && i17 > 0 && i0VarG0.f307248f == 3) {
            return p1.EOk;
        }
        m2.e("MicroMsg.NetSceneDownloadPackage", "securityVerificationChecked Theme failed id:" + i19, null);
        return p1Var;
    }

    @Override // com.tencent.mm.modelbase.n1
    public void setSecurityCheckError(o1 o1Var) {
        r0.fa().S0(this.f307225f, this.f307226g);
    }

    @Override // com.tencent.mm.modelbase.r1
    public int w() {
        return this.f307226g;
    }
}
