package mh4;

import com.tencent.mapsdk.internal.rv;
import java.net.URLDecoder;
import java.util.Collection;
import java.util.LinkedList;
import org.json.JSONArray;
import wq4.vx6;
import wq4.wx6;

/* loaded from: classes9.dex */
public class i1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f305169d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f305170e;

    /* renamed from: f, reason: collision with root package name */
    public final vx6 f305171f;

    /* renamed from: g, reason: collision with root package name */
    public wx6 f305172g;

    /* renamed from: h, reason: collision with root package name */
    public final l1 f305173h;

    public i1(l1 l1Var) {
        this.f305173h = l1Var;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 1161;
        lVar.f66576c = "/cgi-bin/mmsearch-bin/searchsuggestion";
        lVar.f66574a = new vx6();
        lVar.f66575b = new wx6();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f305170e = oVarA;
        vx6 vx6Var = (vx6) oVarA.f66620a.f66594a;
        this.f305171f = vx6Var;
        vx6Var.f412942e = l1Var.f305195b;
        vx6Var.f412944g = l1Var.f305197d;
        int i16 = l1Var.H;
        vx6Var.f412945h = i16 == 0 ? com.tencent.mm.plugin.websearch.o1.a(6) : i16;
        vx6Var.f412941d = l1Var.f305194a;
        vx6Var.f412946i = l2.i();
        vx6Var.f412948n = l1Var.f305199f;
        vx6Var.A = l1Var.f305215v;
        vx6Var.G = l2.g();
        try {
            JSONArray jSONArray = new JSONArray((Collection) l1Var.f305205l);
            vx6Var.f412954t = new LinkedList();
            for (int i17 = 0; i17 < jSONArray.length(); i17++) {
                this.f305171f.f412954t.add(URLDecoder.decode(jSONArray.getString(i17), rv.f32703b));
            }
        } catch (Exception e16) {
            int i18 = uk.b.f373543a;
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebSearch.NetSceneMMWebSuggest", e16, "decode json error", new Object[0]);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f305169d = u0Var;
        return dispatch(sVar, this.f305170e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1161;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        Object[] objArr = {Integer.valueOf(i17), Integer.valueOf(i18), str};
        int i19 = uk.b.f373543a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.NetSceneMMWebSuggest", "onGYNetEnd errType:%s errCode:%s errMsg:%s", objArr);
        this.f305172g = (wx6) this.f305170e.f66621b.f66604a;
        com.tencent.mm.modelbase.u0 u0Var = this.f305169d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
