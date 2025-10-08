package mh4;

import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.net.URLDecoder;
import java.util.Collection;
import java.util.LinkedList;
import org.json.JSONArray;
import wq4.vx6;
import wq4.wx6;

/* loaded from: classes9.dex */
public class v1 extends b implements com.tencent.mm.network.l0 {

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f305310f;

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f305311g;

    /* renamed from: h, reason: collision with root package name */
    public wx6 f305312h;

    public v1(l1 l1Var) {
        String str = l1Var.f305195b;
        this.f305017d = str;
        this.f305018e = l1Var.f305210q;
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebSearch.NetSceneWebSuggest", "keyword is unavailable", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.NetSceneWebSuggest", "Constructors: query=%s", l1Var.f305195b);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        if (l1Var.f305212s == 1) {
            lVar.f66577d = 1747;
            lVar.f66576c = "/cgi-bin/mmux-bin/wxaapp/mmuxwxa_weappsuggestion";
        } else {
            lVar.f66577d = 1161;
            lVar.f66576c = "/cgi-bin/mmsearch-bin/searchsuggestion";
        }
        lVar.f66574a = new vx6();
        lVar.f66575b = new wx6();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f305311g = oVarA;
        vx6 vx6Var = (vx6) oVarA.f66620a.f66594a;
        vx6Var.f412942e = l1Var.f305195b;
        vx6Var.f412944g = l1Var.f305197d;
        int i16 = l1Var.H;
        vx6Var.f412945h = i16 == 0 ? com.tencent.mm.plugin.websearch.o1.a(0) : i16;
        vx6Var.f412941d = l1Var.f305194a;
        vx6Var.f412946i = l2.i();
        vx6Var.f412948n = l1Var.f305199f;
        vx6Var.A = l1Var.f305215v;
        vx6Var.G = l2.g();
        vx6Var.f412957w = l1Var.f305208o;
        if (l1Var.f305214u != null) {
            try {
                vx6Var.B = new com.tencent.mm.protobuf.g(l1Var.f305214u.toByteArray());
            } catch (Exception unused) {
            }
        }
        if (l1Var.f305213t != null) {
            try {
                vx6Var.f412960z = new com.tencent.mm.protobuf.g(l1Var.f305213t.toByteArray());
            } catch (IOException unused2) {
            }
        }
        try {
            JSONArray jSONArray = new JSONArray((Collection) l1Var.f305205l);
            vx6Var.f412954t = new LinkedList();
            for (int i17 = 0; i17 < jSONArray.length(); i17++) {
                vx6Var.f412954t.add(URLDecoder.decode(jSONArray.getString(i17), rv.f32703b));
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebSearch.NetSceneWebSuggest", e16, "decode json error", new Object[0]);
        }
        Object[] objArr = new Object[6];
        objArr[0] = Integer.valueOf(l1Var.f305197d);
        objArr[1] = Boolean.valueOf(vx6Var.f412946i != null);
        objArr[2] = Integer.valueOf(l1Var.f305199f);
        objArr[3] = Integer.valueOf(l1Var.f305197d);
        objArr[4] = Integer.valueOf(l1Var.f305194a);
        objArr[5] = Integer.valueOf(l1Var.f305210q);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.NetSceneWebSuggest", "businessTypeList is %d | contains location = %b | scene=%d | businessType=%d | isHomePage=%b | webViewId=%d", objArr);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f305310f = u0Var;
        return dispatch(sVar, this.f305311g, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1161;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.NetSceneWebSuggest", "netId %d | errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 != 0 || i18 != 0) {
            this.f305310f.onSceneEnd(i17, i18, str, this);
            return;
        }
        wx6 wx6Var = (wx6) this.f305311g.f66621b.f66604a;
        this.f305312h = wx6Var;
        if (wx6Var != null) {
            String str2 = wx6Var.f413832f;
        }
        this.f305310f.onSceneEnd(i17, i18, str, this);
    }
}
