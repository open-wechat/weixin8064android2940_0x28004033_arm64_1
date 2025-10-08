package com.tencent.mm.plugin.topstory.ui.webview;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.mm.R;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.brandservice.api.TransferRequestInfo;
import com.tencent.mm.plugin.brandservice.ui.timeline.preload.p1;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.plugin.websearch.webview.WebSearchWebView;
import com.tencent.mm.repairer.config.search.RepairerConfigTopStoryLogTrace;
import com.tencent.mm.repairer.config.search.RepairerConfigTopStoryPreRequest;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dz0.w6;
import dz0.x7;
import gj4.x2;
import gl.d4;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import mh4.i2;
import mh4.l2;
import nt0.kc;
import nt0.x1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p53.u0;
import pp2.f5;
import pp2.w8;
import rg0.j1;
import rn0.f1;
import rn0.q0;
import sb0.c3;
import tb0.b1;
import v55.c1;
import wq4.fa6;
import wq4.ja6;
import wq4.km3;
import wq4.pu2;
import wq4.qu2;
import wq4.t20;
import wq4.us3;
import wq4.x96;
import yt.q2;

/* loaded from: classes9.dex */
public class l extends ti4.l {

    /* renamed from: l */
    public static final HashSet f165240l;

    /* renamed from: m */
    public static final Set f165241m;

    /* renamed from: e */
    public final j f165242e;

    /* renamed from: f */
    public final WebSearchWebView f165243f;

    /* renamed from: g */
    public final x96 f165244g;

    /* renamed from: h */
    public final LinkedList f165245h;

    /* renamed from: i */
    public final xa0.b0 f165246i;

    /* renamed from: j */
    public boolean f165247j;

    /* renamed from: k */
    public final androidx.lifecycle.k0 f165248k;

    static {
        HashSet hashSet = new HashSet();
        f165240l = hashSet;
        f165241m = new HashSet();
        hashSet.add("launchApplication");
        hashSet.add("openFinderView");
        hashSet.add("openWeApp");
    }

    public l(WebSearchWebView webSearchWebView, x96 x96Var, j jVar, LinkedList linkedList, xa0.b0 b0Var) {
        super(null);
        this.f165245h = new LinkedList();
        this.f165247j = true;
        this.f165248k = ((x7) ((w8) bv4.n0.c(w8.class))).sa(new e0(this));
        this.f165243f = webSearchWebView;
        this.f165244g = x96Var;
        this.f165242e = jVar;
        this.f165245h = linkedList;
        this.f165246i = b0Var;
    }

    @JavascriptInterface
    public void checkHaoKanCommentPermission(String str) {
        m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "checkHaoKanCommentPermission, params = %s.", str);
        try {
            WeakReference weakReferenceK = com.tencent.mm.app.x.k();
            Context context = weakReferenceK.get() != null ? (Context) weakReferenceK.get() : null;
            if (context == null) {
                q("notifyHaoKanCommentPermission", false, false);
                m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "checkHaoKanCommentPermission, context = null.", null);
            } else if (!r4.H(a3.e()).getBoolean("tophitory_show_comment_dialog", false)) {
                ti4.k0.f364830a.c(context, new b0(this), false);
            } else {
                q("notifyHaoKanCommentPermission", true, false);
                m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "checkHaoKanCommentPermission, isgrant no dilaog.", null);
            }
        } catch (Exception e16) {
            m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "notifyReddot " + e16.getMessage(), null);
        }
    }

    @JavascriptInterface
    public void checkHaoKanPermission(String str) {
        m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "checkHaoKanPermission, params = %s.", str);
        WeakReference weakReferenceK = com.tencent.mm.app.x.k();
        Context context = weakReferenceK.get() != null ? (Context) weakReferenceK.get() : null;
        if (context == null) {
            q("notifyHaoKanPermission", false, false);
            m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "checkHaoKanPermission context = null.", null);
            return;
        }
        try {
            if (r4.H(a3.e()).getBoolean("tophitory_show_init_dialog", false)) {
                q("notifyHaoKanPermission", true, false);
                m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "checkHaoKanPermission, is grant no dilaog.", null);
            } else {
                a0 a0Var = new a0(this);
                boolean zDa = ((wa0.h0) ((xa0.g0) bv4.n0.c(xa0.g0.class))).da();
                ti4.j0 j0Var = ti4.k0.f364830a;
                if (zDa) {
                    String string = context.getString(R.string.oat);
                    String string2 = context.getString(R.string.oar);
                    ((c3) ((b1) bv4.n0.c(b1.class))).getClass();
                    j0Var.b(context, a0Var, string2, string, true, "tophitory_show_init_dialog");
                } else {
                    b1 b1Var = (b1) bv4.n0.c(b1.class);
                    String string3 = context.getString(R.string.k1c);
                    ((c3) b1Var).getClass();
                    j0Var.d(context, a0Var, string3);
                }
            }
        } catch (Exception e16) {
            m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "notifyReddot " + e16.getMessage(), null);
        }
    }

    @JavascriptInterface
    public void createWebViewForFastLoad(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, -1);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("itemShowTypes");
            ArrayList arrayList = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i16 = 0; i16 < length; i16++) {
                    int iOptInt2 = jSONArrayOptJSONArray.optInt(i16, -1);
                    if (iOptInt2 != -1) {
                        arrayList.add(Integer.valueOf(iOptInt2));
                    }
                }
            }
            if (arrayList.isEmpty()) {
                arrayList.add(0);
            }
            m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "createWebViewForFastLoad openScene: %d, itemShowTypeList: %s", Integer.valueOf(iOptInt), arrayList);
            ((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).x(iOptInt, arrayList);
        } catch (Exception e16) {
            m2.n("MicroMsg.TopStory.TopStoryWebViewJSApi", e16, "createWebViewForFastLoad exception", new Object[0]);
        }
    }

    @JavascriptInterface
    public String disposeUniformReddot(String str) throws JSONException {
        m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "disposeUniformReddot() called with: params = [" + str + "]", null);
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString(ConstantsKinda.INTENT_LITEAPP_PATH, "");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("paths");
            m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "disposeUniformReddot: path:%s,paths:%s", strOptString, jSONArrayOptJSONArray);
            if (!x8.K0(strOptString)) {
                ((w6) ((f5) bv4.n0.c(f5.class))).ke().Q(strOptString);
            }
            if (jSONArrayOptJSONArray != null) {
                for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                    String string = jSONArrayOptJSONArray.getString(i16);
                    if (!x8.K0(string)) {
                        ((w6) ((f5) bv4.n0.c(f5.class))).ke().Q(string);
                    }
                }
            }
            return g().toString();
        } catch (Exception e16) {
            m2.n("MicroMsg.TopStory.TopStoryWebViewJSApi", e16, "disposeUniformReddot  exception", new Object[0]);
            return f().toString();
        }
    }

    @JavascriptInterface
    public String doGoToRecVideoList(String str) {
        m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "doGoToRecVideoList %s", str);
        try {
            ja6 ja6VarP = h94.b0.p(new JSONObject(str));
            if (o() != null) {
                l2.q(((com.tencent.mm.plugin.topstory.ui.home.j) o()).f165004d, ja6VarP, 1);
            }
            return g().toString();
        } catch (Exception e16) {
            m2.n("MicroMsg.TopStory.TopStoryWebViewJSApi", e16, "doGoToRecVideoList", new Object[0]);
            return f().toString();
        }
    }

    @JavascriptInterface
    public void doNegFeedback(String str) throws JSONException {
        m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "doNegFeedback %s", str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("filterDocid") && jSONObject.has("category")) {
                String string = jSONObject.getString("filterDocid");
                ((o94.p) ((o94.o) bv4.n0.c(o94.o.class))).aa().a(jSONObject.getInt("category"), string);
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.TopStory.TopStoryWebViewJSApi", e16, "doNegFeedback", new Object[0]);
        }
    }

    @JavascriptInterface
    public void downloadPageDataForFastLoad(String str) {
        try {
            m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "downloadPageDataForFastLoad params: %s", str);
            JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("itemList");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                int length = jSONArrayOptJSONArray.length();
                for (int i16 = 0; i16 < length; i16++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i16);
                    if (jSONObjectOptJSONObject != null) {
                        String strOptString = jSONObjectOptJSONObject.optString("url", "");
                        if (!x8.K0(strOptString)) {
                            int iOptInt = jSONObjectOptJSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, -1);
                            ((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).getClass();
                            if (p1.e(iOptInt)) {
                                int iOptInt2 = jSONObjectOptJSONObject.optInt("item_show_type", -1);
                                String strOptString2 = jSONObjectOptJSONObject.optString("brand_user_name", "");
                                m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "downloadPageDataForFastLoad itemShowType: %d, openScene: %d, url: %s, brandUserName: %s", Integer.valueOf(iOptInt2), Integer.valueOf(iOptInt), strOptString, strOptString2);
                                ((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).c(strOptString, iOptInt2, iOptInt, strOptString2, new Object[0]);
                            } else {
                                m2.s("MicroMsg.TopStory.TopStoryWebViewJSApi", "downloadPageDataForFastLoad can not preload openScene: %d", Integer.valueOf(iOptInt));
                            }
                        }
                    }
                }
                return;
            }
            m2.e("MicroMsg.TopStory.TopStoryWebViewJSApi", "downloadPageDataForFastLoad item list is empty", null);
        } catch (Exception e16) {
            m2.n("MicroMsg.TopStory.TopStoryWebViewJSApi", e16, "createWebViewForFastLoad exception", new Object[0]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JavascriptInterface
    public void extTransfer(String str) {
        Exception e16;
        String strOptString;
        TransferRequestInfo transferRequestInfo;
        JSONObject jSONObject;
        IPCString iPCString;
        m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "TopStoryTransfer extTransfer, paramsStr = %s", str);
        String str2 = null;
        try {
            jSONObject = new JSONObject(str);
            strOptString = jSONObject.optString("objectid", "");
            try {
                transferRequestInfo = new TransferRequestInfo();
            } catch (Exception e17) {
                e16 = e17;
            }
        } catch (Exception e18) {
            e16 = e18;
            strOptString = "";
        }
        try {
            transferRequestInfo.f88494d = 1;
            transferRequestInfo.f88496f = jSONObject.optString("scope", "");
            us3 us3Var = new us3();
            transferRequestInfo.f88498h = us3Var;
            us3Var.f411925d = jSONObject.optString("reqUrl", "");
            transferRequestInfo.f88498h.f411926e = jSONObject.optString("reqBody", "");
            transferRequestInfo.f88498h.f411927f = x8.D1(jSONObject.optString("cgiCmdId", ""), 0);
            transferRequestInfo.f88498h.f411929h = x8.D1(jSONObject.optString(oa.b.METHOD, ""), 0);
            transferRequestInfo.f88499i = jSONObject.optBoolean("is_security_check", false);
            String strOptString2 = jSONObject.optString("debug_env", "");
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (v9.f182561c && (iPCString = (IPCString) com.tencent.mm.ipcinvoker.d0.f(z9.f182650b, new IPCString(strOptString2), n0.class)) != null) {
                m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "getTransferDebugIPSync key: %s, result: %s", strOptString2, iPCString.f64406d);
                str2 = iPCString.f64406d;
            }
            if (str2 == null) {
                str2 = "";
            }
            transferRequestInfo.f88505r = str2;
            transferRequestInfo.f88495e = "weixin://resourceid/TopStories/";
            try {
                String strOptString3 = jSONObject.optString("header", "");
                if (!x8.K0(strOptString3)) {
                    JSONObject jSONObject2 = new JSONObject(strOptString3);
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        String strOptString4 = jSONObject2.optString(next, "");
                        km3 km3Var = new km3();
                        km3Var.f403255d = next;
                        km3Var.f403256e = strOptString4;
                        transferRequestInfo.f88498h.f411928g.push(km3Var);
                    }
                }
            } catch (Exception e19) {
                m2.n("MicroMsg.TopStory.TopStoryWebViewJSApi", e19, "TopStoryTransfer extTransfer parseTransferRequestInfo exception", new Object[0]);
            }
        } catch (Exception e26) {
            e16 = e26;
            str2 = transferRequestInfo;
            m2.n("MicroMsg.TopStory.TopStoryWebViewJSApi", e16, "TopStoryTransfer extTransfer", new Object[0]);
            transferRequestInfo = str2;
            ((vk1.m) ((sj1.y) j1.s(sj1.y.class))).c(transferRequestInfo, new o0(this, strOptString));
        }
        ((vk1.m) ((sj1.y) j1.s(sj1.y.class))).c(transferRequestInfo, new o0(this, strOptString));
    }

    @JavascriptInterface
    public String fetchNumReddot(String str) {
        fa6 fa6Var;
        m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "lxl fetchNumReddot %s", str);
        try {
            int iS = ((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).aa().s();
            fa6 fa6VarR = ((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).aa().r();
            g94.p pVarAa = ((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).aa();
            synchronized (pVarAa.f236891d) {
                fa6Var = x8.L0(pVarAa.f236891d) ? null : (fa6) pVarAa.f236891d.getFirst();
            }
            r(fa6Var.f398926d, fa6VarR.f398926d, fa6Var.f398939t, fa6VarR.f398939t, iS, fa6VarR.f398940u);
            return g().toString();
        } catch (Exception unused) {
            return f().toString();
        }
    }

    @JavascriptInterface
    public String fetchReddot(String str) {
        m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "lxl fetchReddot %s", str);
        try {
            fa6 fa6Var = ((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).aa().f236889b;
            if (fa6Var != null) {
                s(fa6Var.f398926d, fa6Var.f398934o, fa6Var.f398931i);
            }
            return g().toString();
        } catch (Exception unused) {
            return f().toString();
        }
    }

    @JavascriptInterface
    public void fetchSearchConfig(String str) {
        m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "FetchSearchConfig invoked", null);
        i2.f(null, u51.p.CTRL_INDEX, 0L, null, true);
    }

    @JavascriptInterface
    public String fetchUniformReddot(String str) {
        m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "fetchUniformReddot() called with: params = [" + str + "]", null);
        try {
            if (!x8.K0(str)) {
                w(new JSONObject(str).optString(ConstantsKinda.INTENT_LITEAPP_PATH, ""));
            }
            return g().toString();
        } catch (Exception e16) {
            m2.n("MicroMsg.TopStory.TopStoryWebViewJSApi", e16, "fetchUniformReddot  exception", new Object[0]);
            return f().toString();
        }
    }

    @JavascriptInterface
    public String fetchUniformReddotList(String str) throws JSONException {
        m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "fetchUniformReddot() called with: params = [" + str + "]", null);
        try {
            l94.a aVar = new l94.a();
            if (!x8.K0(str)) {
                JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("pathList");
                new ArrayList();
                if (jSONArrayOptJSONArray != null) {
                    for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                        aVar.k().add(u94.a.f371617a.a(jSONArrayOptJSONArray.getJSONObject(i16).getString(ConstantsKinda.INTENT_LITEAPP_PATH)));
                    }
                }
                x3.h(new d0(this, aVar));
            }
            return g().toString();
        } catch (Exception e16) {
            m2.n("MicroMsg.TopStory.TopStoryWebViewJSApi", e16, "fetchUniformReddotList  exception", new Object[0]);
            return f().toString();
        }
    }

    @JavascriptInterface
    public String getSearchData(String str) throws JSONException {
        m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "getSearchData %s", str);
        if (o() != null) {
            ((com.tencent.mm.plugin.topstory.ui.home.j) o()).W = true;
        }
        long jC = kc.c();
        x96 x96Var = this.f165244g;
        o94.u.b(x96Var, "getSearchData", jC);
        try {
            JSONObject jSONObject = new JSONObject(str);
            x96 x96Var2 = new x96();
            LinkedList linkedList = x96Var2.f414137o;
            x96Var2.f414138p = x96Var.f414138p;
            x96Var2.f414133h = jSONObject.optString("query", "");
            x96Var2.f414132g = jSONObject.optInt("offset", 0);
            x96Var2.f414134i = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 21);
            x96Var2.f414130e = jSONObject.optString("sessionId", "");
            x96Var2.f414131f = jSONObject.optString("subSessionId", "");
            x96Var2.f414129d = jSONObject.optString("searchId", "");
            x96Var2.f414136n = jSONObject.optString("requestId", "");
            x96Var2.f414141s = jSONObject.optInt("tagId", 0);
            x96Var2.f414142t = jSONObject.optString("navigationId", "");
            x96Var2.f414145w = o1.b();
            x96Var2.D = jSONObject.optBoolean("directRequest", false);
            x96Var2.B = jSONObject.optString("homeMsgId", "");
            x96Var2.C = jSONObject.optString("redPointMsgId", "");
            String strOptString = jSONObject.optString("extReqParams", "");
            if (!x8.K0(strOptString)) {
                JSONArray jSONArray = new JSONArray(strOptString);
                for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i16);
                    t20 t20Var = new t20();
                    t20Var.f410410d = jSONObject2.optString("key", "");
                    t20Var.f410411e = jSONObject2.optInt("uintValue", 0);
                    t20Var.f410412f = jSONObject2.optString("textValue", "");
                    linkedList.add(t20Var);
                }
            }
            LinkedList linkedList2 = this.f165245h;
            if (linkedList2 != null && !linkedList2.isEmpty()) {
                linkedList.addAll(linkedList2);
            }
            if (((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da().k0().size() > 0) {
                x96Var2.A = new pu2();
                for (BallInfo ballInfo : ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da().k0()) {
                    int i17 = ballInfo.f87634d;
                    if (i17 == 2 || i17 == 50) {
                        String strG = ballInfo.g("rawUrl", "");
                        if (!x8.K0(strG)) {
                            if (!strG.startsWith("https://" + w9.a(R.string.fy9) + "/s")) {
                                if (strG.startsWith("http://" + w9.a(R.string.fy9) + "/s")) {
                                }
                            }
                            qu2 qu2Var = new qu2();
                            qu2Var.f408499d = strG;
                            x96Var2.A.f407646d.add(qu2Var);
                            m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "add float ball url %s", strG);
                        }
                    }
                }
            }
            int iG = c1.f378898a.g(new RepairerConfigTopStoryPreRequest());
            m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "channelId = %s directRequest = %s preRequestMode = %s", Integer.valueOf(x96Var2.f414141s), Boolean.valueOf(x96Var2.D), Integer.valueOf(iG));
            j jVar = this.f165242e;
            if (iG == 1) {
                jVar.d(x96Var2, true, x96Var2.D, o() == null ? 0 : ((com.tencent.mm.plugin.topstory.ui.home.j) o()).K);
            } else {
                if (iG == 2) {
                    x96Var2.D = false;
                }
                String strC = jVar.c(x96Var2);
                if (x8.K0(strC) || x96Var2.D) {
                    jVar.d(x96Var2, true, x96Var2.D, o() == null ? 0 : ((com.tencent.mm.plugin.topstory.ui.home.j) o()).K);
                } else {
                    m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "use cache callback", null);
                    u(strC);
                }
            }
            return g().toString();
        } catch (Exception e16) {
            m2.n("MicroMsg.TopStory.TopStoryWebViewJSApi", e16, "getSearchData", new Object[0]);
            return f().toString();
        }
    }

    @Override // ti4.l
    @JavascriptInterface
    public String getSearchDisplayNameList(String str) throws JSONException {
        try {
            JSONArray jSONArray = new JSONArray(new JSONObject(str).optString("data"));
            JSONArray jSONArray2 = new JSONArray();
            for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i16);
                String string = "";
                String string2 = jSONObject.has(d4.COL_ID) ? jSONObject.getString(d4.COL_ID) : "";
                if (jSONObject.has("userName")) {
                    string = jSONObject.getString("userName");
                }
                ((o53.a) ((u0) bv4.n0.c(u0.class))).getClass();
                String strC = x1.c(string);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(d4.COL_ID, string2);
                jSONObject2.put("userName", string);
                jSONObject2.put("displayName", strC);
                jSONArray2.put(jSONObject2);
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("ret", 0);
            jSONObject3.put("data", jSONArray2.toString());
            return jSONObject3.toString();
        } catch (Exception e16) {
            m2.n("MicroMsg.TopStory.TopStoryWebViewJSApi", e16, "getSearchDisplayNameList", new Object[0]);
            return f().toString();
        }
    }

    @JavascriptInterface
    public String getTopStoryTabConfig(String str) {
        return i2.d("topstoryTopTabParam").toString();
    }

    @JavascriptInterface
    public String hideNavBarShadow(String str) {
        m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "lxl hideNavBarShadow %s", str);
        try {
            com.tencent.mm.plugin.topstory.ui.home.j jVar = (com.tencent.mm.plugin.topstory.ui.home.j) o();
            jVar.getClass();
            jVar.f165004d.runOnUiThread(new com.tencent.mm.plugin.topstory.ui.home.s(jVar));
            return g().toString();
        } catch (Exception unused) {
            return f().toString();
        }
    }

    @Override // ti4.l
    public int k() {
        return 2;
    }

    public final void n(String str, HashMap map) {
        final String strA = x2.a(str, map, false, "");
        this.f165243f.post(new Runnable() { // from class: com.tencent.mm.plugin.topstory.ui.webview.l$$d
            @Override // java.lang.Runnable
            public final void run() {
                l lVar = this.f165255d;
                lVar.getClass();
                b.a(lVar, "wxadInvoke", strA);
            }
        });
    }

    public final com.tencent.mm.plugin.topstory.ui.home.a o() {
        vh4.c cVar = this.f381850a;
        if (cVar != null) {
            return (com.tencent.mm.plugin.topstory.ui.home.a) cVar;
        }
        return null;
    }

    @JavascriptInterface
    public String observeUniformReddot(String str) {
        m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "observeUniformReddot() called with: params = [" + str + "]", null);
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("paths");
            Set set = f165241m;
            if (jSONArrayOptJSONArray != null) {
                for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                    ((HashSet) set).add(jSONArrayOptJSONArray.getString(i16));
                }
            } else {
                ((HashSet) set).clear();
            }
            ((x7) ((w8) bv4.n0.c(w8.class))).Fa(((com.tencent.mm.plugin.topstory.ui.home.j) o()).f165004d, this.f165248k);
            return g().toString();
        } catch (Exception e16) {
            m2.n("MicroMsg.TopStory.TopStoryWebViewJSApi", e16, "observeUniformReddot  exception", new Object[0]);
            return f().toString();
        }
    }

    @JavascriptInterface
    public void onWebPageUrlExposed(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("urlList");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                int iOptInt = jSONObject.optInt("bizType", 0);
                ArrayList arrayList = new ArrayList();
                int length = jSONArrayOptJSONArray.length();
                for (int i16 = 0; i16 < length; i16++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i16);
                    if (jSONObjectOptJSONObject != null) {
                        String strOptString = jSONObjectOptJSONObject.optString("url", "");
                        if (!x8.K0(strOptString)) {
                            sj1.b0 b0Var = new sj1.b0();
                            b0Var.f356750a = strOptString;
                            b0Var.f356758i = jSONObjectOptJSONObject.optString("extInfo", "");
                            b0Var.f356752c = 213;
                            b0Var.f356759j = jSONObjectOptJSONObject.optInt("bizScene", 0);
                            b0Var.f356751b = jSONObjectOptJSONObject.optString("prefetchId", "");
                            arrayList.add(b0Var);
                        }
                    }
                }
                m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "onWebPageUrlExposed bizType: %s, preAuthInfoList size: %s", Integer.valueOf(iOptInt), Integer.valueOf(arrayList.size()));
                if (arrayList.isEmpty()) {
                    m2.e("MicroMsg.TopStory.TopStoryWebViewJSApi", "onWebPageUrlExposed preAuthList is empty", null);
                    return;
                } else if (iOptInt == 1) {
                    ((rj1.c1) ((sj1.f0) j1.s(sj1.f0.class))).i(arrayList);
                    return;
                } else {
                    ((rj1.c1) ((sj1.f0) j1.s(sj1.f0.class))).h(arrayList);
                    return;
                }
            }
            m2.e("MicroMsg.TopStory.TopStoryWebViewJSApi", "onWebPageUrlExposed url list is empty", null);
        } catch (Exception e16) {
            m2.n("MicroMsg.TopStory.TopStoryWebViewJSApi", e16, "onWebPageUrlExposed exception", new Object[0]);
        }
    }

    @JavascriptInterface
    public String openProfileWithOpenId(String str) throws JSONException {
        m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "openProfileWithOpenId %s", str);
        try {
            String string = new JSONObject(str).getString("openId");
            if (!x8.K0(string)) {
                Context contextP = p();
                wu0.g gVar = o94.u.f317452a;
                k94.d dVar = new k94.d(string);
                j1.d().a(2830, new o94.w(dVar, contextP));
                j1.d().g(dVar);
            }
            return g().toString();
        } catch (Exception unused) {
            return f().toString();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0166 A[Catch: Exception -> 0x01f7, TryCatch #1 {Exception -> 0x01f7, blocks: (B:51:0x001f, B:60:0x0047, B:85:0x01ee, B:61:0x005e, B:65:0x0088, B:67:0x00af, B:69:0x00ba, B:77:0x00ce, B:79:0x0166, B:80:0x016c, B:82:0x0172, B:83:0x019d, B:75:0x00c8, B:84:0x01aa), top: B:91:0x001f, inners: #0 }] */
    @android.webkit.JavascriptInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String openSearchWebView(java.lang.String r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 512
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.topstory.ui.webview.l.openSearchWebView(java.lang.String):java.lang.String");
    }

    @JavascriptInterface
    public String openWeAppPage(String str) {
        m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "openWeAppPage %s", str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
            appBrandStatObject.f82713f = 1115;
            ((oc) ((b5) bv4.n0.c(b5.class))).Fa(((wa0.f0) ((h94.z) bv4.n0.c(h94.z.class))).aa(), jSONObject.getString("userName"), jSONObject.getString("appid"), jSONObject.optInt("debugMode", 0), 0, jSONObject.getString(ConstantsKinda.INTENT_LITEAPP_PATH), appBrandStatObject);
            return g().toString();
        } catch (Exception e16) {
            m2.n("MicroMsg.TopStory.TopStoryWebViewJSApi", e16, "openWeAppPage", new Object[0]);
            return f().toString();
        }
    }

    @JavascriptInterface
    public String openWowColikeSetting(String str) {
        m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "openWowColikeSetting %s", str);
        try {
            o94.u.t(((wa0.f0) ((h94.z) bv4.n0.c(h94.z.class))).aa(), "normal");
            return g().toString();
        } catch (Exception e16) {
            m2.n("MicroMsg.TopStory.TopStoryWebViewJSApi", e16, "openWowColikeSetting", new Object[0]);
            return f().toString();
        }
    }

    public final Context p() {
        BaseMvvmActivity baseMvvmActivity;
        return (o() == null || (baseMvvmActivity = ((com.tencent.mm.plugin.topstory.ui.home.j) o()).f165004d) == null) ? a3.f181960a : baseMvvmActivity;
    }

    @JavascriptInterface
    public String postComments(String str) {
        m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "lxl postComments %s", str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f165242e.getClass();
            j1.d().g(new k94.f(jSONObject));
            return g().toString();
        } catch (Exception unused) {
            return f().toString();
        }
    }

    @JavascriptInterface
    public String preloadLiteApp(String str) {
        m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "preloadLiteApp() called with: params = [" + str + "]", null);
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("appId");
            if (x8.K0(strOptString)) {
                m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "preloadLiteApp fail. appId is null", null);
                return f().toString();
            }
            if (jSONObject.optBoolean("onlyUpdate", false)) {
                if (((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Zb(strOptString) == null) {
                    m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "preloadLiteApp update success.", null);
                    return g().toString();
                }
                ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Ia(strOptString, null);
                m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "preloadLiteApp update success.", null);
                return g().toString();
            }
            if (jSONObject.optBoolean("onlyDownload", false)) {
                ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Ia(strOptString, null);
                m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "preloadLiteApp download success.", null);
                return g().toString();
            }
            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).ld(p(), strOptString, jSONObject.has(ConstantsKinda.INTENT_LITEAPP_PATH) ? jSONObject.optString(ConstantsKinda.INTENT_LITEAPP_PATH) : "", jSONObject.optBoolean("onlyPreLoadBaseLib", false) ? "updateBaseLibPath" : "preloadLiteApp");
            return g().toString();
        } catch (JSONException e16) {
            m2.n("MicroMsg.TopStory.TopStoryWebViewJSApi", e16, "observeUniformReddot  exception", new Object[0]);
            return f().toString();
        }
    }

    public final void q(String str, boolean z16, boolean z17) {
        m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "notifyJsEvent, fun = %s, granted = %s, dialogShowed = %s.", str, Boolean.valueOf(z16), Boolean.valueOf(z17));
        x3.h(new c0(this, z16, z17, str));
    }

    @JavascriptInterface
    public String queryWebCommCgi(String str) {
        m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "lxl queryWebCommCgi %s", str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("requestId", "");
            String strOptString2 = jSONObject.optString("commReq", "");
            this.f165242e.getClass();
            j1.d().g(new k94.a(strOptString, strOptString2));
            return g().toString();
        } catch (Exception unused) {
            return f().toString();
        }
    }

    public void r(String str, String str2, int i16, int i17, int i18, String str3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("beginMsgId", str);
            jSONObject.put("endMsgId", str2);
            jSONObject.put("beginSeq", i16);
            jSONObject.put("endSeq", i17);
            jSONObject.put("reddotNum", i18);
            jSONObject.put("extInfo", str3);
            x3.h(new h0(this, jSONObject));
        } catch (JSONException e16) {
            m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "notifyNumReddotChange " + e16.getMessage(), null);
        }
    }

    @JavascriptInterface
    public String renderFinish(String str) {
        m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "renderFinish %s", str);
        try {
            ((com.tencent.mm.plugin.topstory.ui.home.j) o()).u();
        } catch (Exception e16) {
            m2.n("MicroMsg.TopStory.TopStoryWebViewJSApi", e16, "renderFinish error", new Object[0]);
        }
        return g().toString();
    }

    public void s(String str, long j16, int i16) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("msgId", str);
            jSONObject.put("latestTimeStamp", j16);
            jSONObject.put("reddotType", i16);
            x3.h(new i0(this, jSONObject));
        } catch (JSONException e16) {
            m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "notifyReddot " + e16.getMessage(), null);
        }
    }

    @JavascriptInterface
    public String searchDataHasResult(String str) {
        m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "searchDataHasResult %s", str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("tagId", 0);
            int iOptInt2 = jSONObject.optInt("resultCount", 0);
            if (h94.b0.l(iOptInt)) {
                if (iOptInt2 > 0) {
                    j1.u().d().x(y2.USERINFO_TOP_STORY_HAS_HAOKAN_RESULT_INT, 1);
                } else {
                    j1.u().d().x(y2.USERINFO_TOP_STORY_HAS_HAOKAN_RESULT_INT, 0);
                }
            }
            return g().toString();
        } catch (Exception e16) {
            m2.n("MicroMsg.TopStory.TopStoryWebViewJSApi", e16, "searchDataHasResult", new Object[0]);
            return f().toString();
        }
    }

    @JavascriptInterface
    public String setComments(String str) {
        m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "lxl setComments %s", str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f165242e.getClass();
            j1.d().g(new k94.j(jSONObject));
            return g().toString();
        } catch (Exception unused) {
            return f().toString();
        }
    }

    @JavascriptInterface
    public String shareImage(String str) {
        m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "lxl shareImage %s", str);
        try {
            String strOptString = new JSONObject(str).optString("imagePath");
            if (TextUtils.isEmpty(strOptString)) {
                return f().toString();
            }
            BaseMvvmActivity baseMvvmActivity = ((com.tencent.mm.plugin.topstory.ui.home.j) o()).f165004d;
            i1 i1Var = new i1((Context) baseMvvmActivity, 1, false);
            i1Var.f198461i = new q(this);
            i1Var.f198469q = new r(this, baseMvvmActivity, strOptString);
            i1Var.f198453d = new s(this);
            i1Var.u();
            return g().toString();
        } catch (Throwable unused) {
            return f().toString();
        }
    }

    @JavascriptInterface
    public String showNavBarShadow(String str) throws JSONException, NumberFormatException {
        m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "lxl showNavBarShadow %s", str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("color");
            String strSubstring = string.substring(1, string.length());
            int i16 = (int) (jSONObject.getDouble("alpha") * 255.0d);
            int i17 = Integer.parseInt(strSubstring, 16);
            com.tencent.mm.plugin.topstory.ui.home.j jVar = (com.tencent.mm.plugin.topstory.ui.home.j) o();
            jVar.getClass();
            jVar.f165004d.runOnUiThread(new com.tencent.mm.plugin.topstory.ui.home.r(jVar, i17, i16));
            return g().toString();
        } catch (Exception unused) {
            return f().toString();
        }
    }

    @JavascriptInterface
    public String stage(String str) {
        try {
            m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "stage %s", str);
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.keys() != null) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    long jOptLong = jSONObject.optLong(next);
                    x96 x96Var = this.f165244g;
                    if (jOptLong < 0) {
                        o94.u.b(x96Var, next, kc.c());
                    } else {
                        o94.u.b(x96Var, next, jOptLong);
                    }
                }
            }
            return g().toString();
        } catch (Exception e16) {
            m2.n("MicroMsg.TopStory.TopStoryWebViewJSApi", e16, "stage", new Object[0]);
            return f().toString();
        }
    }

    @JavascriptInterface
    public String startSearchItemDetailPage(String str) {
        boolean z16;
        Intent intent;
        m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "startSearchItemDetailPage %s", str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("jumpUrl", "");
            String strOptString2 = jSONObject.optString("publishId", "");
            Intent intent2 = new Intent();
            intent2.putExtra("KPublisherId", strOptString2);
            intent2.putExtra("srcUsername", jSONObject.optString("srcUserName"));
            intent2.putExtra("geta8key_scene", 64);
            int iOptInt = jSONObject.optInt("openScene", 10000);
            int iOptInt2 = jSONObject.optInt("subScene", -1);
            int iOptInt3 = jSONObject.optInt("itemType", -1);
            intent2.putExtra(com.tencent.mm.ui.x2.f199141j, iOptInt3);
            intent2.putExtra("KWebPrefetcherId", jSONObject.optString("prefetchId", ""));
            sj1.u uVar = (sj1.u) j1.s(sj1.u.class);
            int iCurrentTimeMillis = ((int) System.currentTimeMillis()) / 1000;
            ((rj1.f0) uVar).getClass();
            String strA = rn0.f0.a(strOptString, iOptInt, iOptInt2, iCurrentTimeMillis);
            intent2.putExtra("rawUrl", strA);
            m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "jump url = %s, publishId = %s", strA, strOptString2);
            if (iOptInt3 == 5) {
                Bundle bundle = new Bundle();
                ((xt.i) ((q2) bv4.n0.c(q2.class))).getClass();
                f1 f1Var = new f1();
                f1Var.f347360m = jSONObject.optString("srcUserName");
                f1Var.f347361n = jSONObject.optString("srcDisplayName");
                q0 q0Var = f1Var.f347364q;
                q0Var.f347509e = strA;
                q0Var.f347508d = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                f1Var.f347364q.f347515n = jSONObject.optString("digest");
                f1Var.f347364q.f347513i = jSONObject.optString("cover");
                q0 q0Var2 = f1Var.f347364q;
                q0Var2.f347516o = iOptInt3;
                q0Var2.f347512h = jSONObject.optInt("pubTime");
                f1Var.f347364q.f347519q = jSONObject.optInt("duration");
                f1Var.f347364q.E = jSONObject.optInt(V2TXJSAdapterConstants.PUSHER_KEY_RESOLUTION_WIDTH);
                f1Var.f347364q.F = jSONObject.optInt(V2TXJSAdapterConstants.PUSHER_KEY_RESOLUTION_HEIGHT);
                f1Var.f347364q.G = jSONObject.optString(TPReportKeys.Common.COMMON_VID);
                f1Var.b(bundle);
                intent2.putExtras(bundle);
                z16 = true;
            } else {
                z16 = false;
            }
            m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "openScene:%s, subScene:%s, itemType:%s", Integer.valueOf(iOptInt), Integer.valueOf(iOptInt2), Integer.valueOf(iOptInt3));
            ((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).getClass();
            if (p1.e(7)) {
                intent = intent2;
                if (((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).M(((com.tencent.mm.plugin.topstory.ui.home.j) o()).f165004d, strA, iOptInt3, z16, iOptInt, iOptInt2, intent2)) {
                    m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "startSearchItemDetailPage jump to TmplWebview", null);
                }
                return g().toString();
            }
            intent = intent2;
            m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "startSearchItemDetailPage jump to WebViewUI", null);
            oq4.l.j(((com.tencent.mm.plugin.topstory.ui.home.j) o()).f165004d, "webview", ".ui.tools.WebViewUI", intent, null);
            return g().toString();
        } catch (Exception e16) {
            m2.n("MicroMsg.TopStory.TopStoryWebViewJSApi", e16, "reportSearchRealTimeReport", new Object[0]);
            return f().toString();
        }
    }

    public void t(String str) throws JSONException {
        x96 x96Var = this.f165244g;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("state", str);
            jSONObject.put("sessionId", x96Var.f414130e);
            jSONObject.put("subSessionId", x96Var.f414131f);
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, x96Var.f414134i);
            x3.h(new x(this, jSONObject));
        } catch (Exception unused) {
        }
    }

    public void u(String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("json", str);
            jSONObject.put("newQuery", this.f165247j);
            jSONObject.put("isCache", false);
            x3.h(new g0(this, jSONObject));
        } catch (Exception unused) {
        }
    }

    @JavascriptInterface
    public String updateNumReddot(String str) throws JSONException {
        m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "lxl updateNumReddot %s", str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            ((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).aa().k("", jSONObject.getLong("latestTimeStamp"), false, jSONObject.getInt(TPReportKeys.Common.COMMON_SEQ), true);
            return g().toString();
        } catch (Exception e16) {
            m2.n("MicroMsg.TopStory.TopStoryWebViewJSApi", e16, "lxl updateNumReddot", new Object[0]);
            return f().toString();
        }
    }

    @JavascriptInterface
    public String updateReddotTimeStamps(String str) {
        m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "updateReddotTimeStamps %s", str);
        try {
            ((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).aa().J(new JSONObject(str).optLong("reddotTimeStamps", 0L));
            return g().toString();
        } catch (Exception e16) {
            m2.n("MicroMsg.TopStory.TopStoryWebViewJSApi", e16, "updateReddotTimeStamps", new Object[0]);
            return f().toString();
        }
    }

    public void v(String str, int i16, int i17, String str2, boolean z16) throws JSONException {
        m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "onTabSelected: %s, %s, %s, %s", str, Integer.valueOf(i16), Integer.valueOf(i17), str2);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("tabInfo", str);
            jSONObject.put("contentReddot", i16);
            jSONObject.put("numberReddot", i17);
            jSONObject.put("msgId", str2);
            jSONObject.put("isByScroll", z16);
        } catch (JSONException e16) {
            m2.s("MicroMsg.TopStory.TopStoryWebViewJSApi", "onTabSelected json exception: " + e16.getMessage(), null);
        }
        b.a(this, "onTabSelected", jSONObject.toString());
    }

    public void w(String str) {
        try {
            m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "onUniformReddotDataChanged() called with: path = [" + str + "]", null);
            x3.h(new f0(this, u94.a.f371617a.a(str)));
        } catch (Exception e16) {
            m2.n("MicroMsg.TopStory.TopStoryWebViewJSApi", e16, "onUniformReddotDataChanged  exception", new Object[0]);
        }
    }

    @JavascriptInterface
    public String webViewUIReady(String str) {
        x96 x96Var = this.f165244g;
        try {
            if (this.f165247j) {
                this.f165247j = false;
                if (o() != null) {
                    com.tencent.mm.plugin.topstory.ui.home.j jVar = (com.tencent.mm.plugin.topstory.ui.home.j) o();
                    jVar.X = true;
                    x3.h(new com.tencent.mm.plugin.topstory.ui.home.p(jVar));
                }
                o94.u.b(x96Var, "webViewUIReady", kc.c());
                if (c1.f378898a.g(new RepairerConfigTopStoryLogTrace()) == 1) {
                    m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", o94.u.x(x96Var), null);
                }
            }
            return g().toString();
        } catch (Exception unused) {
            return f().toString();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0056  */
    @android.webkit.JavascriptInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void wxadInvoke(java.lang.String r10, java.lang.String r11, final java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 431
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.topstory.ui.webview.l.wxadInvoke(java.lang.String, java.lang.String, java.lang.String):void");
    }
}
