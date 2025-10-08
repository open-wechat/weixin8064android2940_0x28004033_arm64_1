package bk1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.jk5;
import wq4.kk5;

/* loaded from: classes5.dex */
public class e0 extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f16609d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.o f16610e;

    /* renamed from: f, reason: collision with root package name */
    public final String f16611f;

    /* renamed from: g, reason: collision with root package name */
    public final long f16612g;

    /* renamed from: h, reason: collision with root package name */
    public kk5 f16613h;

    /* renamed from: i, reason: collision with root package name */
    public final int f16614i;

    public e0(String str, long j16, int i16) {
        this.f16611f = str;
        this.f16612g = j16;
        this.f16614i = i16;
        m2.j("MicroMsg.NetSceneSearchHomePageNew", "Constructors: keyword (%s) , businessType (%d), scene (%d)", str, Long.valueOf(j16), Integer.valueOf(i16));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        m2.j("MicroMsg.NetSceneSearchHomePageNew", "doScene", null);
        this.f16609d = u0Var;
        String str = this.f16611f;
        if (x8.K0(str)) {
            m2.e("MicroMsg.NetSceneSearchHomePageNew", "keyword is unavailable", null);
            return -1;
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 1070;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/bizsearch/homepage";
        lVar.f66574a = new jk5();
        lVar.f66575b = new kk5();
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f16610e = oVarA;
        jk5 jk5Var = (jk5) oVarA.f66620a.f66594a;
        jk5Var.f402490e = str;
        jk5Var.f402491f = l.a();
        long j16 = this.f16612g;
        jk5Var.f402489d = j16;
        jk5Var.f402492g = this.f16614i;
        m2.j("MicroMsg.NetSceneSearchHomePageNew", "businessTypeList is %d", Long.valueOf(j16));
        return dispatch(sVar, this.f16610e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1070;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        com.tencent.mm.modelbase.o oVar;
        m2.j("MicroMsg.NetSceneSearchHomePageNew", "netId (%d) , errType (%d) , errCode (%d) , errMsg (%s)", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0 && (oVar = this.f16610e) != null) {
            this.f16613h = (kk5) oVar.f66621b.f66604a;
        }
        u0 u0Var = this.f16609d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
