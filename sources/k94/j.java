package k94;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONObject;
import wq4.ba6;
import wq4.ca6;
import wq4.ma6;

/* loaded from: classes14.dex */
public class j extends n1 implements l0 {

    /* renamed from: d */
    public u0 f287867d;

    /* renamed from: e */
    public final o f287868e;

    /* renamed from: f */
    public final long f287869f = System.currentTimeMillis();

    /* renamed from: g */
    public final ma6 f287870g;

    public j(JSONObject jSONObject) {
        l lVar = new l();
        lVar.f66577d = 2802;
        lVar.f66576c = "/cgi-bin/mmsearch-bin/topstorypluginsetcomment";
        lVar.f66574a = new ba6();
        lVar.f66575b = new ca6();
        o oVarA = lVar.a();
        this.f287868e = oVarA;
        ba6 ba6Var = (ba6) oVarA.f66620a.f66594a;
        ba6Var.f395397d = jSONObject.optString("docId", "");
        ba6Var.f395398e = jSONObject.optString("commentId", "");
        ba6Var.f395399f = jSONObject.optInt("opType", 0);
        ba6Var.f395400g = jSONObject.optString("requestId", "");
        ba6Var.f395401h = jSONObject.optString("content", "");
        ba6Var.f395402i = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        ba6Var.f395403m = jSONObject.optString("searchId", "");
        ba6Var.f395404n = jSONObject.optInt("subScene", 0);
        ba6Var.f395405o = jSONObject.optString(TPReportKeys.Common.COMMON_VID, "");
        ba6Var.f395406p = jSONObject.optString("byPass", "");
        ba6Var.f395407q = 0;
        m2.j("MicroMsg.TopStory.NetSceneTopStorySetComment", "TopStoryPluginSetCommentRequest %s, %s, %s, %s, %s, %s, %s, %s, %s, %s", ba6Var.f395397d, ba6Var.f395398e, Integer.valueOf(ba6Var.f395399f), ba6Var.f395400g, ba6Var.f395401h, Integer.valueOf(ba6Var.f395402i), ba6Var.f395403m, Integer.valueOf(ba6Var.f395404n), ba6Var.f395405o, ba6Var.f395406p);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f287867d = u0Var;
        return dispatch(sVar, this.f287868e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2802;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.TopStory.NetSceneTopStorySetComment", "netId %d | errType %d | errCode %d | errMsg %s useTime %d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str, Long.valueOf(System.currentTimeMillis() - this.f287869f));
        this.f287867d.onSceneEnd(i17, i18, str, this);
    }

    public j(ma6 ma6Var, String str, int i16, String str2, int i17, String str3, int i18, String str4, String str5, int i19) {
        this.f287870g = ma6Var;
        l lVar = new l();
        lVar.f66577d = 2802;
        lVar.f66576c = "/cgi-bin/mmsearch-bin/topstorypluginsetcomment";
        lVar.f66574a = new ba6();
        lVar.f66575b = new ca6();
        o oVarA = lVar.a();
        this.f287868e = oVarA;
        ba6 ba6Var = (ba6) oVarA.f66620a.f66594a;
        ba6Var.f395397d = str;
        ba6Var.f395398e = "";
        ba6Var.f395399f = i16;
        ba6Var.f395400g = str2;
        ba6Var.f395401h = "";
        ba6Var.f395402i = i17;
        ba6Var.f395403m = str3;
        ba6Var.f395404n = i18;
        ba6Var.f395405o = str4;
        ba6Var.f395406p = str5;
        ba6Var.f395407q = i19;
        m2.j("MicroMsg.TopStory.NetSceneTopStorySetComment", "TopStoryPluginSetCommentRequest %s, %s, %s, %s, %s, %s, %s, %s, %s, %s", str, "", Integer.valueOf(i16), ba6Var.f395400g, ba6Var.f395401h, Integer.valueOf(ba6Var.f395402i), ba6Var.f395403m, Integer.valueOf(ba6Var.f395404n), ba6Var.f395405o, ba6Var.f395406p);
    }
}
