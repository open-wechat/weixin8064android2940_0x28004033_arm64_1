package eq3;

import bv4.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import nt0.n8;
import wq4.cr5;
import wq4.dr5;
import wq4.hs6;
import wq4.nh5;
import yy0.j1;

/* loaded from: classes9.dex */
public class n extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public u0 f223156d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f223157e;

    /* renamed from: f */
    public byte[] f223158f;

    /* renamed from: g */
    public int f223159g;

    public n(int i16, float f16, float f17, int i17, int i18, String str, String str2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new cr5();
        lVar.f66575b = new dr5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/shakereport";
        lVar.f66577d = 161;
        lVar.f66578e = 56;
        lVar.f66579f = 1000000056;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f223157e = oVarA;
        cr5 cr5Var = (cr5) oVarA.f66620a.f66594a;
        m2.j("MicroMsg.NetSceneShakeReport", "share reprot %f %f", Float.valueOf(f17), Float.valueOf(f16));
        cr5Var.f396711d = i16;
        cr5Var.f396712e = f16;
        cr5Var.f396713f = f17;
        cr5Var.f396714g = i17;
        cr5Var.f396715h = str;
        cr5Var.f396716i = str2;
        cr5Var.f396719o = i18;
        cr5Var.f396717m = x8.j1((Integer) n8.b().q().l(4107, null), 0);
        int iQ1 = x8.q1((Integer) n8.b().q().l(4106, null));
        cr5Var.f396718n = iQ1;
        n8.b().q().w(4106, Integer.valueOf(iQ1 + 1));
        try {
            hs6 hs6Var = new hs6();
            nh5 nh5Var = new nh5();
            nh5Var.d(xc3.r.INSTANCE.l());
            hs6Var.f401007f = nh5Var;
            nh5 nh5Var2 = new nh5();
            nh5Var2.d(hs6Var.toByteArray());
            cr5Var.f396721q = nh5Var2;
        } catch (Throwable unused) {
        }
        ((i50.u) ((j50.x) n0.c(j50.x.class))).aa(2002, f16, f17, i17);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f223156d = u0Var;
        return dispatch(sVar, this.f223157e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 161;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        com.tencent.mm.modelbase.o oVar = this.f223157e;
        dr5 dr5Var = (dr5) oVar.f66621b.f66604a;
        this.f223159g = v0Var.getRespObj().getRetCode();
        if (i17 == 0 && i18 == 0) {
            this.f223158f = j1.d(dr5Var.f397554d);
        }
        this.f223156d.onSceneEnd(i17, i18, str, this);
    }
}
