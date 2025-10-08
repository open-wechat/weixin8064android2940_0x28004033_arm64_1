package k94;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.ax6;
import wq4.zw6;

/* loaded from: classes5.dex */
public class a extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f287837d;

    /* renamed from: e, reason: collision with root package name */
    public final o f287838e;

    /* renamed from: f, reason: collision with root package name */
    public final long f287839f = System.currentTimeMillis();

    /* renamed from: g, reason: collision with root package name */
    public final String f287840g;

    public a(String str, String str2) {
        l lVar = new l();
        lVar.f66577d = 2582;
        lVar.f66576c = "/cgi-bin/mmsearch-bin/searchwebcomm";
        lVar.f66574a = new zw6();
        lVar.f66575b = new ax6();
        o oVarA = lVar.a();
        this.f287838e = oVarA;
        zw6 zw6Var = (zw6) oVarA.f66620a.f66594a;
        zw6Var.f416449d = str2;
        zw6Var.f416450e = str;
        this.f287840g = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f287837d = u0Var;
        return dispatch(sVar, this.f287838e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2582;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.TopStory.NetSceneSearchWebComm", "netId %d | errType %d | errCode %d | errMsg %s useTime %d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str, Long.valueOf(System.currentTimeMillis() - this.f287839f));
        this.f287837d.onSceneEnd(i17, i18, str, this);
    }
}
