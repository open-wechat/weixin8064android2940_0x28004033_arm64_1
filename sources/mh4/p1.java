package mh4;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.io.IOException;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.a74;
import wq4.ku6;
import wq4.lu6;
import wq4.sj6;
import wq4.sv3;

/* loaded from: classes.dex */
public class p1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f305258d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f305259e;

    /* renamed from: f, reason: collision with root package name */
    public final int f305260f;

    /* renamed from: g, reason: collision with root package name */
    public final int f305261g;

    /* renamed from: h, reason: collision with root package name */
    public int f305262h = -1;

    /* renamed from: i, reason: collision with root package name */
    public a2 f305263i;

    public p1(Map map, int i16, int i17) throws JSONException {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ku6();
        lVar.f66575b = new lu6();
        lVar.f66576c = "/cgi-bin/mmux-bin/wxaapp/weappsearchguide";
        lVar.f66577d = 1866;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f305258d = oVarA;
        this.f305261g = i17;
        this.f305260f = i16;
        sv3 sv3VarI = l2.i();
        ku6 ku6Var = (ku6) oVarA.f66620a.f66594a;
        if (sv3VarI != null) {
            ku6Var.f403467d = sv3VarI.f410223e;
            ku6Var.f403468e = sv3VarI.f410222d;
        }
        ku6Var.f403469f = com.tencent.mm.plugin.websearch.o1.b();
        ku6Var.f403470g = com.tencent.mm.plugin.websearch.o1.a(3);
        ku6Var.f403471h = com.tencent.mm.plugin.websearch.o1.e(map, "statSessionId");
        ku6Var.f403472i = com.tencent.mm.plugin.websearch.o1.d(map, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        String strE = com.tencent.mm.plugin.websearch.o1.e(map, "extReqParams");
        if (!x8.K0(strE)) {
            try {
                JSONArray jSONArray = new JSONArray(strE);
                ku6Var.f403473m = new LinkedList();
                for (int i18 = 0; i18 < jSONArray.length(); i18++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i18);
                    sj6 sj6Var = new sj6();
                    sj6Var.f409927d = jSONObject.optString("key", "");
                    sj6Var.f409928e = jSONObject.optLong("uintValue", 0L);
                    sj6Var.f409929f = jSONObject.optString("textValue", "");
                    ku6Var.f403473m.push(sj6Var);
                }
            } catch (Exception unused) {
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.NetSceneWeAppSearchGuide", "weappsearchguide req, version = %d, sessionId = %s, scene = %d, extParam = %s", Integer.valueOf(ku6Var.f403470g), ku6Var.f403471h, Integer.valueOf(ku6Var.f403472i), strE);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f305259e = u0Var;
        return dispatch(sVar, this.f305258d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return this.f305258d.f66623d;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        byte[] byteArray;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.NetSceneWeAppSearchGuide", "onGYNetEnd, errType = %d, errCode = %d, errMsg = %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        a2 a2Var = new a2(this.f305260f, (lu6) this.f305258d.f66621b.f66604a, this.f305261g);
        this.f305263i = a2Var;
        String strA = lh3.l.a();
        a74 a74Var = new a74();
        a74Var.f394500d = a2Var.f305008a;
        a74Var.f394501e = a2Var.f305009b;
        a74Var.f394502f = a2Var.f305010c;
        a74Var.f394503g = a2Var.f305011d;
        a74Var.f394504h = a2Var.f305012e;
        try {
            byteArray = a74Var.toByteArray();
        } catch (IOException unused) {
            byteArray = null;
        }
        if (byteArray != null) {
            r6 r6Var = new r6(strA, a2.a(a2Var.f305008a));
            if (!r6Var.r().m()) {
                r6Var.r().H();
            }
            if (r6Var.m()) {
                r6Var.l();
            }
            w6.T(r6Var.o(), byteArray, 0, byteArray.length);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.SearchGuideCacheObj", "SearchGuideCacheObj saved, scene:%d", Integer.valueOf(a2Var.f305008a));
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebSearch.SearchGuideCacheObj", "SearchGuideCacheObj toBytes fail, scene:%d!", Integer.valueOf(a2Var.f305008a));
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f305259e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
