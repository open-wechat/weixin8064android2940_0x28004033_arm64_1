package hu1;

import com.tencent.mm.autogen.mmdata.rpt.EmoticonStoreActionStruct;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;

/* loaded from: classes10.dex */
public final class i0 implements com.tencent.mm.plugin.lite.r {

    /* renamed from: a */
    public final com.tencent.mm.plugin.lite.s f265216a;

    /* renamed from: b */
    public final String f265217b;

    /* renamed from: c */
    public String f265218c;

    /* renamed from: d */
    public int f265219d;

    /* renamed from: e */
    public int f265220e;

    /* renamed from: f */
    public String f265221f;

    /* renamed from: g */
    public final String f265222g;

    /* renamed from: h */
    public int f265223h;

    public i0(com.tencent.mm.plugin.lite.s store, String pid) {
        kotlin.jvm.internal.o.g(store, "store");
        kotlin.jvm.internal.o.g(pid, "pid");
        this.f265216a = store;
        this.f265217b = "MicroMsg.emoji.MMEmotionStoreDetailLiteAppLogic";
        this.f265218c = "";
        this.f265221f = "";
        this.f265222g = "";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.tencent.mm.plugin.lite.r
    public boolean onDispatch(long j16, String str, Object obj, int i16) throws JSONException {
        String strSubstring;
        if (str != null) {
            strSubstring = str.substring(12);
            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        } else {
            strSubstring = null;
        }
        String str2 = this.f265217b;
        m2.j(str2, "store action: " + strSubstring + " with data: " + obj, null);
        if (strSubstring != null) {
            switch (strSubstring.hashCode()) {
                case -2053980658:
                    if (strSubstring.equals("installFinish")) {
                        m2.j(str2, "installFinish: " + obj, null);
                        return true;
                    }
                    break;
                case -1914266481:
                    if (strSubstring.equals("reportEmoticonStoreActionIfNeeded")) {
                        m2.j(str2, "reportEmoticonStoreActionIfNeeded: " + obj, null);
                        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type org.json.JSONObject");
                        EmoticonStoreActionStruct emoticonStoreActionStructB = EmojiLogic.b();
                        emoticonStoreActionStructB.u(this.f265218c);
                        emoticonStoreActionStructB.f53306f = ((JSONObject) obj).getInt("action");
                        emoticonStoreActionStructB.f53305e = this.f265223h;
                        emoticonStoreActionStructB.f53311k = this.f265219d;
                        emoticonStoreActionStructB.f53312l = this.f265220e;
                        emoticonStoreActionStructB.s(this.f265221f);
                        emoticonStoreActionStructB.v(this.f265222g);
                        emoticonStoreActionStructB.k();
                        return true;
                    }
                    break;
                case -1540952043:
                    if (strSubstring.equals("uninstallFinish")) {
                        m2.j(str2, "uninstallFinish: " + obj, null);
                        return true;
                    }
                    break;
                case -537567105:
                    if (strSubstring.equals("isRewardClose")) {
                        m2.j(str2, "isRewardClose: " + obj, null);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("isClose", ((((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("EmotionRewardOption", 0) & 1) != 1 ? 1 : 0) ^ 1);
                        this.f265216a.c(j16, i16, jSONObject.toString());
                        return true;
                    }
                    break;
                case 1906768663:
                    if (strSubstring.equals("updateAlbumDetail")) {
                        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type org.json.JSONObject");
                        JSONObject jSONObject2 = (JSONObject) obj;
                        String string = jSONObject2.getString("pid");
                        kotlin.jvm.internal.o.f(string, "getString(...)");
                        this.f265218c = string;
                        this.f265219d = jSONObject2.getInt("thirdPartyLinkId");
                        this.f265220e = jSONObject2.getInt("thirdPartyLinkStatus");
                        String string2 = jSONObject2.getString("thirdPartyLinkReportInfo");
                        kotlin.jvm.internal.o.f(string2, "getString(...)");
                        this.f265221f = string2;
                        return true;
                    }
                    break;
            }
        }
        return false;
    }
}
