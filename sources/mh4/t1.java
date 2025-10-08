package mh4;

import java.util.List;
import wq4.b74;
import wq4.c74;

/* loaded from: classes8.dex */
public class t1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f305292d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f305293e;

    /* renamed from: f, reason: collision with root package name */
    public c74 f305294f;

    /* renamed from: g, reason: collision with root package name */
    public final int f305295g;

    /* renamed from: h, reason: collision with root package name */
    public final int f305296h;

    /* renamed from: i, reason: collision with root package name */
    public final int f305297i;

    /* renamed from: m, reason: collision with root package name */
    public final String f305298m;

    /* renamed from: n, reason: collision with root package name */
    public final String f305299n;

    public t1(int i16, int i17, int i18, int i19, String str, long j16, String str2, String str3, String str4) {
        this(i16, i17, i18, i19, str, j16, str2, str3, str4, null);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f305292d = u0Var;
        return dispatch(sVar, this.f305293e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1048;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.NetSceneWebSearchGuide", "netId %d | errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 != 0 || i18 != 0) {
            e2.g(207, this.f305296h, this.f305299n, "", "", 0, true, this.f305298m, false, "", "", 1048);
            this.f305292d.onSceneEnd(i17, i18, str, this);
        } else {
            c74 c74Var = (c74) this.f305293e.f66621b.f66604a;
            this.f305294f = c74Var;
            e2.g(207, this.f305296h, this.f305299n, "", c74Var.f396211f, 0, true, this.f305298m, true, "", "", 1048);
            this.f305292d.onSceneEnd(i17, i18, str, this);
        }
    }

    public t1(int i16, int i17, int i18, int i19, String str, long j16, String str2, String str3, String str4, List list) {
        this.f305296h = i16;
        this.f305297i = i19;
        this.f305295g = i17;
        this.f305298m = str2;
        this.f305299n = str3;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.NetSceneWebSearchGuide", "scene %d, h5Version=%d type=%d", Integer.valueOf(i16), Integer.valueOf(i18), Integer.valueOf(i17));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 1048;
        lVar.f66576c = "/cgi-bin/mmsearch-bin/searchguide";
        lVar.f66574a = new b74();
        lVar.f66575b = new c74();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f305293e = oVarA;
        b74 b74Var = (b74) oVarA.f66620a.f66594a;
        b74Var.f395347d = i16;
        b74Var.f395348e = i18;
        b74Var.f395349f = l2.i();
        b74Var.f395350g = i17;
        b74Var.f395351h = str;
        b74Var.f395352i = j16;
        b74Var.f395353m = str3;
        b74Var.f395354n = str4;
        b74Var.f395355o = l2.g();
        if (list != null) {
            b74Var.f395356p.addAll(list);
        }
        e2.g(204, i16, str3, "", "", 0, true, str2, true, null, "", i17);
    }
}
