package bk1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.vj5;
import wq4.wj5;

/* loaded from: classes5.dex */
public class d0 extends n1 implements l0 {

    /* renamed from: d */
    public u0 f16599d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.o f16600e;

    /* renamed from: f */
    public wj5 f16601f;

    /* renamed from: g */
    public final String f16602g;

    /* renamed from: h */
    public final long f16603h;

    /* renamed from: i */
    public final int f16604i;

    /* renamed from: m */
    public final int f16605m;

    /* renamed from: n */
    public final String f16606n;

    public d0(String str, long j16, int i16, int i17, String str2) {
        this.f16602g = str;
        this.f16603h = j16;
        this.f16604i = i16;
        this.f16605m = i17;
        this.f16606n = str2;
        m2.j("MicroMsg.NetSceneSearchDetailPageNew", "Constructors: keyword = (%s) , LSB exist () , businessType is (%d) , offset is (%d) , scene is (%d), searchId(%s).", str, Long.valueOf(j16), Integer.valueOf(i16), Integer.valueOf(i17), str2);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f16599d = u0Var;
        String str = this.f16602g;
        if (x8.K0(str)) {
            m2.e("MicroMsg.NetSceneSearchDetailPageNew", "keyword is unavailable.", null);
            return -1;
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 1071;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/bizsearch/detailpage";
        lVar.f66574a = new vj5();
        lVar.f66575b = new wj5();
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f16600e = oVarA;
        vj5 vj5Var = (vj5) oVarA.f66620a.f66594a;
        vj5Var.f412579g = l.a();
        vj5Var.f412577e = str;
        vj5Var.f412576d = this.f16603h;
        vj5Var.f412578f = this.f16604i;
        vj5Var.f412580h = this.f16605m;
        vj5Var.f412583n = this.f16606n;
        return dispatch(sVar, this.f16600e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1071;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        com.tencent.mm.modelbase.o oVar;
        m2.j("MicroMsg.NetSceneSearchDetailPageNew", "netId (%d) , errType (%d) , errCode (%d) , errMsg (%s)", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0 && (oVar = this.f16600e) != null) {
            this.f16601f = (wj5) oVar.f66621b.f66604a;
        }
        u0 u0Var = this.f16599d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
