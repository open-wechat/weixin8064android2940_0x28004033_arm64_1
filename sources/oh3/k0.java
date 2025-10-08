package oh3;

import com.tencent.mm.sdk.platformtools.c4;
import wq4.oy;
import wq4.py;

/* loaded from: classes7.dex */
public class k0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f319724d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f319725e;

    /* renamed from: f */
    public final j0 f319726f;

    public k0(String str, String str2, String str3, int i16, j0 j0Var) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new oy();
        lVar.f66575b = new py();
        lVar.f66576c = "/cgi-bin/micromsg-bin/checkmd5";
        lVar.f66577d = 939;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f319725e = oVarA;
        oy oyVar = (oy) oVarA.f66620a.f66594a;
        oyVar.f406881d = str;
        oyVar.f406882e = str2;
        oyVar.f406883f = str3;
        oyVar.f406884g = i16;
        this.f319726f = j0Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneCheckMd5", "summersafecdn NetSceneCheckMd5 fileid[%s], md5[%s], newmd5[%s], crc[%d], stack[%s]", str, str2, str3, Integer.valueOf(i16), new c4());
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f319724d = u0Var;
        return dispatch(sVar, this.f319725e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 939;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneCheckMd5", "summersafecdn onGYNetEnd [%d, %d, %s]", Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f319724d.onSceneEnd(i17, i18, str, this);
        j0 j0Var = this.f319726f;
        if (j0Var != null) {
            if (i17 != 0 || i18 != 0) {
                j0Var.a("", i17, i18);
            } else {
                py pyVar = (py) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
                j0Var.a(pyVar != null ? pyVar.f407751d : "", i17, i18);
            }
        }
    }
}
