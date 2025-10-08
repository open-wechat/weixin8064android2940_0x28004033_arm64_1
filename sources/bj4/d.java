package bj4;

import bv4.n0;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.feature.emoji.api.j6;
import com.tencent.mm.feature.emoji.api.v5;
import com.tencent.mm.feature.emoji.api.z5;
import com.tencent.mm.feature.emoji.k0;
import com.tencent.mm.feature.emoji.q0;
import com.tencent.mm.feature.emoji.z1;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.search.data.SimilarEmojiQueryModel;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import mh4.h1;
import mh4.k1;
import mh4.l1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;
import sb0.a3;
import tb0.a1;

/* loaded from: classes9.dex */
public final class d implements u0 {

    /* renamed from: d */
    public u0 f16530d;

    /* renamed from: e */
    public SimilarEmojiQueryModel f16531e;

    /* renamed from: f */
    public int f16532f;

    /* renamed from: g */
    public int f16533g;

    /* renamed from: h */
    public String f16534h = "";

    /* renamed from: i */
    public String f16535i = "Similar" + System.currentTimeMillis();

    /* renamed from: m */
    public boolean f16536m = true;

    /* renamed from: n */
    public final LinkedList f16537n = new LinkedList();

    public final IEmojiInfo a() {
        SimilarEmojiQueryModel similarEmojiQueryModel = this.f16531e;
        if (similarEmojiQueryModel == null) {
            return null;
        }
        boolean zC = c();
        LinkedList linkedList = this.f16537n;
        if (!zC) {
            ((k0) ((v5) n0.c(v5.class))).getClass();
            EmojiInfo emojiInfo = new EmojiInfo();
            if (linkedList.isEmpty()) {
                linkedList.add(new dq.g(emojiInfo, 107, null, 0, 12, null));
            }
            return emojiInfo;
        }
        IEmojiInfo iEmojiInfoGa = ((q0) ((z5) n0.c(z5.class))).ga(similarEmojiQueryModel.f182667e);
        if (iEmojiInfoGa == null) {
            return null;
        }
        ((EmojiInfo) iEmojiInfoGa).field_catalog = 65;
        if (linkedList.isEmpty()) {
            linkedList.add(new dq.g(iEmojiInfoGa, 100, null, 0, 12, null));
        }
        return iEmojiInfoGa;
    }

    public final void b(u0 callback) {
        SimilarEmojiQueryModel similarEmojiQueryModel;
        String str;
        o.g(callback, "callback");
        m2.j("MicroMsg.SimilarEmoji", "do net request:[" + this.f16531e + ']', null);
        this.f16530d = callback;
        if (this.f16536m && (similarEmojiQueryModel = this.f16531e) != null) {
            if (c()) {
                IEmojiInfo iEmojiInfoGa = ((q0) ((z5) n0.c(z5.class))).ga(similarEmojiQueryModel.f182667e);
                a1 a1Var = (a1) n0.c(a1.class);
                String str2 = similarEmojiQueryModel.f182667e;
                int i16 = this.f16532f;
                String str3 = this.f16535i;
                EmojiInfo emojiInfo = (EmojiInfo) iEmojiInfoGa;
                String str4 = emojiInfo.field_cdnUrl;
                String str5 = emojiInfo.field_aeskey;
                ((a3) a1Var).getClass();
                j1.d().g(new k1(str2, i16, str3, str3, 0, str3, 59, str4, str5));
                return;
            }
            l1 l1Var = new l1();
            l1Var.f305199f = 78;
            SimilarEmojiQueryModel similarEmojiQueryModel2 = this.f16531e;
            if (similarEmojiQueryModel2 == null || (str = similarEmojiQueryModel2.f182666d) == null) {
                str = "";
            }
            l1Var.f305195b = str;
            l1Var.f305197d = 256;
            l1Var.f305201h = 1;
            l1Var.f305196c = this.f16532f;
            l1Var.f305215v = this.f16534h;
            String str6 = this.f16535i;
            l1Var.f305200g = str6;
            l1Var.f305218y = str6;
            ((a3) ((a1) n0.c(a1.class))).getClass();
            j1.d().g(new h1(l1Var));
        }
    }

    public final boolean c() {
        SimilarEmojiQueryModel similarEmojiQueryModel = this.f16531e;
        if (similarEmojiQueryModel != null) {
            return similarEmojiQueryModel.a();
        }
        return false;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws JSONException {
        if (i16 == 0 && i17 == 0) {
            ((a3) ((a1) n0.c(a1.class))).getClass();
            boolean z16 = n1Var instanceof k1;
            LinkedList linkedList = this.f16537n;
            if (z16) {
                ((a3) ((a1) n0.c(a1.class))).getClass();
                String str2 = ((k1) n1Var).f305190o.f406011d;
                boolean z17 = x8.f182599a;
                if (str2 == null) {
                    str2 = "";
                }
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    this.f16532f = jSONObject.optInt("offset", 0);
                    jSONObject.optInt("totalCount", 0);
                    this.f16536m = jSONObject.optBoolean("continueFlag", false);
                    String strOptString = jSONObject.optString("searchID");
                    o.f(strOptString, "optString(...)");
                    this.f16535i = strOptString;
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("items");
                    if ((!linkedList.isEmpty()) && ((dq.g) ph5.n0.g0(linkedList)).f215332c == 104) {
                        linkedList.remove(ph5.n0.g0(linkedList));
                    }
                    if (jSONArrayOptJSONArray == null) {
                        jSONArrayOptJSONArray = new JSONArray();
                    }
                    m2.j("MicroMsg.SimilarEmoji", "similar get more emoji size:" + jSONArrayOptJSONArray.length(), null);
                    int length = jSONArrayOptJSONArray.length();
                    for (int i18 = 0; i18 < length; i18++) {
                        JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i18);
                        ((k0) ((v5) n0.c(v5.class))).getClass();
                        EmojiInfo emojiInfo = new EmojiInfo();
                        ((z1) ((j6) n0.c(j6.class))).aa("MicroMsg.SimilarEmoji", jSONObject2, emojiInfo);
                        linkedList.add(new dq.g(emojiInfo, 103, null, 0, 12, null));
                    }
                    if (this.f16536m) {
                        ((k0) ((v5) n0.c(v5.class))).getClass();
                        linkedList.add(new dq.g(new EmojiInfo(), 104, null, 0, 12, null));
                    }
                } catch (Exception unused) {
                }
            } else {
                ((a3) ((a1) n0.c(a1.class))).getClass();
                if (n1Var instanceof h1) {
                    this.f16533g++;
                    ((a3) ((a1) n0.c(a1.class))).getClass();
                    try {
                        String str3 = ((h1) n1Var).f305160f.f413832f;
                        if (str3 == null) {
                            str3 = "{}";
                        }
                        JSONObject jSONObject3 = new JSONObject(str3);
                        this.f16532f = jSONObject3.optInt("offset", 0);
                        this.f16536m = jSONObject3.optInt("continueFlag", 0) == 1;
                        String strOptString2 = jSONObject3.optString("searchID", "");
                        o.f(strOptString2, "optString(...)");
                        this.f16535i = strOptString2;
                        JSONObject jSONObjectOptJSONObject = jSONObject3.optJSONArray("data").optJSONObject(0);
                        jSONObjectOptJSONObject.optInt("totalCount", 0);
                        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("items");
                        if ((!linkedList.isEmpty()) && ((dq.g) ph5.n0.g0(linkedList)).f215332c == 104) {
                            linkedList.removeLast();
                        }
                        if (jSONArrayOptJSONArray2 == null) {
                            jSONArrayOptJSONArray2 = new JSONArray();
                        }
                        m2.j("MicroMsg.SimilarEmoji", "websearch get more emoji size:" + jSONArrayOptJSONArray2.length(), null);
                        int length2 = jSONArrayOptJSONArray2.length();
                        for (int i19 = 0; i19 < length2; i19++) {
                            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i19);
                            if (jSONObjectOptJSONObject2 != null) {
                                ((k0) ((v5) n0.c(v5.class))).getClass();
                                EmojiInfo emojiInfo2 = new EmojiInfo();
                                ((z1) ((j6) n0.c(j6.class))).aa("MicroMsg.SimilarEmoji", jSONObjectOptJSONObject2, emojiInfo2);
                                String strOptString3 = jSONObjectOptJSONObject2.optString("docID", "");
                                o.f(strOptString3, "optString(...)");
                                linkedList.add(new dq.g(emojiInfo2, 103, strOptString3, this.f16533g));
                            }
                        }
                        if (this.f16536m) {
                            ((k0) ((v5) n0.c(v5.class))).getClass();
                            linkedList.add(new dq.g(new EmojiInfo(), 104, null, 0, 12, null));
                        }
                    } catch (Exception e16) {
                        m2.n("MicroMsg.SimilarEmoji", e16, "resultObj", new Object[0]);
                    }
                }
            }
        }
        u0 u0Var = this.f16530d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i16, i17, str, n1Var);
        }
    }
}
