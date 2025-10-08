package ti4;

import bv4.n0;
import com.tencent.mm.autogen.events.FTSEmojiDownloadedEvent;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.plugin.websearch.webview.WebSearchImageData$ftsEmojiDownloadedListener$1;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import dl.p9;
import gl.d4;
import ht4.o0;
import ht4.u0;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ti4.m;
import ti4.s;
import ti4.t;

/* loaded from: classes.dex */
public abstract class s extends a implements o0 {

    /* renamed from: e */
    public final String f364835e;

    /* renamed from: f */
    public final HashMap f364836f;

    /* renamed from: g */
    public final HashMap f364837g;

    /* renamed from: h */
    public final WebSearchImageData$ftsEmojiDownloadedListener$1 f364838h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.tencent.mm.plugin.websearch.webview.WebSearchImageData$ftsEmojiDownloadedListener$1, com.tencent.mm.sdk.event.IListener] */
    public s(m uiComponent) {
        super(uiComponent);
        kotlin.jvm.internal.o.g(uiComponent, "uiComponent");
        this.f364835e = "MicroMsg.WebSearch.WebSearchImageData";
        this.f364836f = new HashMap();
        this.f364837g = new HashMap();
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        ?? r06 = new IListener<FTSEmojiDownloadedEvent>(b0Var) { // from class: com.tencent.mm.plugin.websearch.webview.WebSearchImageData$ftsEmojiDownloadedListener$1
            {
                this.__eventId = 1327212386;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                t tVarC;
                FTSEmojiDownloadedEvent event = (FTSEmojiDownloadedEvent) iEvent;
                o.g(event, "event");
                s sVar = this.f171684d;
                p9 p9Var = event.f51579g;
                if (p9Var.f213819a == 2) {
                    m2.j(sVar.f364835e, "emoji download callback %s", p9Var.f213825g);
                    if (sVar.f364836f.containsKey(event.f51579g.f213825g)) {
                        synchronized (sVar.f364836f) {
                            HashSet hashSet = (HashSet) sVar.f364836f.get(event.f51579g.f213825g);
                            JSONArray jSONArray = new JSONArray();
                            o.d(hashSet);
                            Iterator it = hashSet.iterator();
                            while (it.hasNext()) {
                                String str = (String) it.next();
                                String str2 = "weixin://fts/emoji?path=" + event.f51580h.f213907a;
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    jSONObject.put(d4.COL_ID, str);
                                    jSONObject.put("src", str2);
                                } catch (JSONException unused) {
                                }
                                jSONArray.put(jSONObject);
                            }
                            m mVarB = sVar.b();
                            if (mVarB != null && (tVarC = mVarB.c()) != null) {
                                String string = jSONArray.toString();
                                o.f(string, "toString(...)");
                                tVarC.n(0, string);
                            }
                        }
                    }
                }
                return false;
            }
        };
        this.f364838h = r06;
        r06.alive();
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) n0.c(rt.a0.class))).getClass();
        b1.ma().add(this);
    }

    public final m b() {
        o oVar = this.f364784d;
        if (oVar instanceof m) {
            return (m) oVar;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x017b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00b0 A[Catch: Exception -> 0x01a5, TryCatch #0 {Exception -> 0x01a5, blocks: (B:65:0x0013, B:67:0x0025, B:76:0x0064, B:78:0x007e, B:97:0x0169, B:98:0x017b, B:79:0x0096, B:81:0x00a5, B:84:0x00be, B:83:0x00b0, B:85:0x00d2, B:87:0x0112, B:88:0x0129, B:90:0x0138, B:93:0x0151, B:92:0x0143, B:99:0x0184, B:101:0x018a, B:103:0x0190, B:105:0x0196), top: B:115:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0143 A[Catch: Exception -> 0x01a5, TryCatch #0 {Exception -> 0x01a5, blocks: (B:65:0x0013, B:67:0x0025, B:76:0x0064, B:78:0x007e, B:97:0x0169, B:98:0x017b, B:79:0x0096, B:81:0x00a5, B:84:0x00be, B:83:0x00b0, B:85:0x00d2, B:87:0x0112, B:88:0x0129, B:90:0x0138, B:93:0x0151, B:92:0x0143, B:99:0x0184, B:101:0x018a, B:103:0x0190, B:105:0x0196), top: B:115:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0169 A[Catch: Exception -> 0x01a5, TryCatch #0 {Exception -> 0x01a5, blocks: (B:65:0x0013, B:67:0x0025, B:76:0x0064, B:78:0x007e, B:97:0x0169, B:98:0x017b, B:79:0x0096, B:81:0x00a5, B:84:0x00be, B:83:0x00b0, B:85:0x00d2, B:87:0x0112, B:88:0x0129, B:90:0x0138, B:93:0x0151, B:92:0x0143, B:99:0x0184, B:101:0x018a, B:103:0x0190, B:105:0x0196), top: B:115:0x0013 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(java.lang.String r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 447
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ti4.s.c(java.lang.String):void");
    }

    public final void d(int i16, String data) throws JSONException {
        m mVarB;
        t tVarC;
        HashSet hashSet;
        t tVarC2;
        kotlin.jvm.internal.o.g(data, "data");
        if (i16 != 1) {
            JSONArray jSONArray = new JSONArray(data);
            JSONArray jSONArray2 = new JSONArray();
            for (int i17 = 0; i17 < jSONArray.length(); i17++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i17);
                JSONObject jSONObject2 = new JSONObject();
                String string = jSONObject.getString(d4.COL_ID);
                String string2 = jSONObject.getString("imageUrl");
                jSONObject2.put(d4.COL_ID, string);
                jSONObject2.put("src", string2);
                jSONArray2.put(jSONObject2);
            }
            m mVarB2 = b();
            if (mVarB2 == null || (tVarC2 = mVarB2.c()) == null) {
                return;
            }
            String string3 = jSONArray2.toString();
            kotlin.jvm.internal.o.f(string3, "toString(...)");
            tVarC2.n(0, string3);
            return;
        }
        try {
            JSONArray jSONArray3 = new JSONArray(data);
            JSONArray jSONArray4 = new JSONArray();
            String str = null;
            for (int i18 = 0; i18 < jSONArray3.length(); i18++) {
                JSONObject jSONObject3 = jSONArray3.getJSONObject(i18);
                int iOptInt = jSONObject3.optInt("emojiType");
                String strOptString = jSONObject3.optString(d4.COL_ID);
                if (iOptInt == 2) {
                    FTSEmojiDownloadedEvent fTSEmojiDownloadedEvent = new FTSEmojiDownloadedEvent();
                    p9 p9Var = fTSEmojiDownloadedEvent.f51579g;
                    p9Var.f213819a = 3;
                    p9Var.f213825g = jSONObject3.optString("md5");
                    fTSEmojiDownloadedEvent.f51579g.f213820b = jSONObject3.optString("designerId");
                    fTSEmojiDownloadedEvent.f51579g.f213823e = jSONObject3.optString("aesKey");
                    fTSEmojiDownloadedEvent.f51579g.f213824f = jSONObject3.optString("encryptUrl");
                    fTSEmojiDownloadedEvent.f51579g.f213826h = jSONObject3.optString("productID");
                    fTSEmojiDownloadedEvent.f51579g.f213822d = jSONObject3.optString("express");
                    fTSEmojiDownloadedEvent.f51579g.f213821c = jSONObject3.optString("imageUrl");
                    fTSEmojiDownloadedEvent.e();
                    if (w6.k(fTSEmojiDownloadedEvent.f51580h.f213907a)) {
                        str = "weixin://fts/emoji?path=" + fTSEmojiDownloadedEvent.f51580h.f213907a;
                        m2.j(this.f364835e, "path=%s", fTSEmojiDownloadedEvent.f51580h.f213907a);
                    } else {
                        synchronized (this.f364836f) {
                            if (!this.f364836f.containsKey(fTSEmojiDownloadedEvent.f51579g.f213825g) || (hashSet = (HashSet) this.f364836f.get(fTSEmojiDownloadedEvent.f51579g.f213825g)) == null) {
                                hashSet = new HashSet();
                            }
                            hashSet.add(strOptString);
                        }
                        fTSEmojiDownloadedEvent.f51579g.f213819a = 1;
                        fTSEmojiDownloadedEvent.e();
                    }
                    if (str != null) {
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put(d4.COL_ID, strOptString);
                        jSONObject4.put("src", str);
                        jSONArray4.put(jSONObject4);
                        str = null;
                    }
                } else if (iOptInt != 4) {
                    JSONObject jSONObject5 = new JSONObject();
                    jSONObject5.put(d4.COL_ID, strOptString);
                    jSONObject5.put("src", jSONObject3.optString("imageUrl"));
                    jSONArray4.put(jSONObject5);
                } else {
                    JSONObject jSONObject6 = new JSONObject();
                    jSONObject6.put(d4.COL_ID, strOptString);
                    jSONObject6.put("src", jSONObject3.optString(ShareConstants.DEXMODE_RAW));
                    jSONArray4.put(jSONObject6);
                }
            }
            if (jSONArray4.length() <= 0 || (mVarB = b()) == null || (tVarC = mVarB.c()) == null) {
                return;
            }
            String string4 = jSONArray4.toString();
            kotlin.jvm.internal.o.f(string4, "toString(...)");
            tVarC.n(0, string4);
        } catch (JSONException | Exception unused) {
        }
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, u0 u0Var) {
        String string;
        t tVarC;
        Object obj;
        synchronized (this.f364837g) {
            m2.j(this.f364835e, "event %s\uff0ceventData %s", str, String.valueOf(u0Var));
            if (u0Var == null || (obj = u0Var.f264845d) == null || (string = obj.toString()) == null) {
                string = "";
            }
            if (this.f364837g.containsKey(string)) {
                m2.j(this.f364835e, "notify avatar changed %s", string);
                JSONArray jSONArray = new JSONArray();
                HashSet<String> hashSet = (HashSet) this.f364837g.get(string);
                if (hashSet != null) {
                    for (String str2 : hashSet) {
                        ((com.tencent.mm.feature.avatar.w) ((rt.a0) n0.c(rt.a0.class))).getClass();
                        String str3 = "weixin://fts/avatar?path=" + b1.da().f(string, false, false);
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put(d4.COL_ID, str2);
                            jSONObject.put("src", str3);
                        } catch (Exception unused) {
                        }
                        jSONArray.put(jSONObject);
                    }
                }
                m mVarB = b();
                if (mVarB != null && (tVarC = mVarB.c()) != null) {
                    String string2 = jSONArray.toString();
                    kotlin.jvm.internal.o.f(string2, "toString(...)");
                    tVarC.n(0, string2);
                }
                this.f364837g.remove(string);
            }
        }
    }
}
