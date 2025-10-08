package k94;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONObject;
import wq4.aa6;
import wq4.z96;

/* loaded from: classes9.dex */
public class f extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f287852d;

    /* renamed from: e, reason: collision with root package name */
    public final o f287853e;

    /* renamed from: f, reason: collision with root package name */
    public final long f287854f = System.currentTimeMillis();

    public f(JSONObject jSONObject) {
        l lVar = new l();
        lVar.f66577d = 2906;
        lVar.f66576c = "/cgi-bin/mmsearch-bin/topstorypluginpostcomment";
        lVar.f66574a = new z96();
        lVar.f66575b = new aa6();
        o oVarA = lVar.a();
        this.f287853e = oVarA;
        z96 z96Var = (z96) oVarA.f66620a.f66594a;
        z96Var.f415861d = jSONObject.optString("requestId", "");
        z96Var.f415862e = jSONObject.optString("docId", "");
        z96Var.f415863f = jSONObject.optString("content", "");
        z96Var.f415864g = jSONObject.optString("replyId", "");
        z96Var.f415865h = jSONObject.optString("subReplyId", "");
        z96Var.f415866i = jSONObject.optString("docUrl", "");
        z96Var.f415867m = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "");
        z96Var.f415868n = jSONObject.optString("searchId", "");
        z96Var.f415869o = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        z96Var.f415870p = jSONObject.optInt("subScene", 0);
        z96Var.f415872r = jSONObject.optString(TPReportKeys.Common.COMMON_VID, "");
        z96Var.f415871q = jSONObject.optString("byPass", "");
        z96Var.f415873s = 0;
        m2.j("MicroMsg.TopStory.NetSceneTopStoryPostComment", "TopStoryPluginPostCommentRequest %s, %s, %s, %s, %s, %s, %s, %s, %s, %s", z96Var.f415861d, z96Var.f415862e, z96Var.f415863f, z96Var.f415864g, z96Var.f415865h, z96Var.f415866i, z96Var.f415867m, z96Var.f415868n, Integer.valueOf(z96Var.f415869o), Integer.valueOf(z96Var.f415870p));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f287852d = u0Var;
        return dispatch(sVar, this.f287853e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2906;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.TopStory.NetSceneTopStoryPostComment", "netId %d | errType %d | errCode %d | errMsg %s useTime %d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str, Long.valueOf(System.currentTimeMillis() - this.f287854f));
        this.f287852d.onSceneEnd(i17, i18, str, this);
    }

    public f(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i16, int i17, String str9, String str10, int i18) {
        l lVar = new l();
        lVar.f66577d = 2906;
        lVar.f66576c = "/cgi-bin/mmsearch-bin/topstorypluginpostcomment";
        lVar.f66574a = new z96();
        lVar.f66575b = new aa6();
        o oVarA = lVar.a();
        this.f287853e = oVarA;
        z96 z96Var = (z96) oVarA.f66620a.f66594a;
        z96Var.f415861d = str;
        z96Var.f415862e = str2;
        z96Var.f415863f = str3;
        z96Var.f415864g = str4;
        z96Var.f415865h = str5;
        z96Var.f415866i = str6;
        z96Var.f415867m = str7;
        z96Var.f415868n = str8;
        z96Var.f415869o = i16;
        z96Var.f415870p = i17;
        z96Var.f415872r = str9;
        z96Var.f415871q = str10;
        z96Var.f415873s = i18;
        m2.j("MicroMsg.TopStory.NetSceneTopStoryPostComment", "TopStoryPluginPostCommentRequest %s, %s, %s, %s, %s, %s, %s, %s, %s, %s", str, str2, str3, str4, str5, str6, str7, str8, Integer.valueOf(i16), Integer.valueOf(z96Var.f415870p));
    }

    public f(f fVar) {
        l lVar = new l();
        lVar.f66577d = 2906;
        lVar.f66576c = "/cgi-bin/mmsearch-bin/topstorypluginpostcomment";
        lVar.f66574a = new z96();
        lVar.f66575b = new aa6();
        o oVarA = lVar.a();
        this.f287853e = oVarA;
        z96 z96Var = (z96) oVarA.f66620a.f66594a;
        z96 z96Var2 = (z96) fVar.f287853e.f66620a.f66594a;
        String str = z96Var2.f415861d;
        z96Var.f415861d = str;
        String str2 = z96Var2.f415862e;
        z96Var.f415862e = str2;
        String str3 = z96Var2.f415863f;
        z96Var.f415863f = str3;
        String str4 = z96Var2.f415864g;
        z96Var.f415864g = str4;
        String str5 = z96Var2.f415865h;
        z96Var.f415865h = str5;
        String str6 = z96Var2.f415866i;
        z96Var.f415866i = str6;
        String str7 = z96Var2.f415867m;
        z96Var.f415867m = str7;
        String str8 = z96Var2.f415868n;
        z96Var.f415868n = str8;
        int i16 = z96Var2.f415869o;
        z96Var.f415869o = i16;
        z96Var.f415870p = z96Var2.f415870p;
        z96Var.f415872r = z96Var2.f415872r;
        z96Var.f415871q = z96Var2.f415871q;
        z96Var.f415873s = z96Var2.f415873s;
        m2.j("MicroMsg.TopStory.NetSceneTopStoryPostComment", "TopStoryPluginPostCommentRequest %s, %s, %s, %s, %s, %s, %s, %s, %s, %s", str, str2, str3, str4, str5, str6, str7, str8, Integer.valueOf(i16), Integer.valueOf(z96Var.f415870p));
    }
}
