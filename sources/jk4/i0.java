package jk4;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.plugin.webview.ui.tools.fts.MMFTSSearchTabWebViewUI;
import com.tencent.mm.plugin.webview.ui.tools.fts.j4;
import com.tencent.mm.plugin.webview.ui.tools.fts.k4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import mh4.e2;
import mh4.z0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.b1;
import ph5.c1;
import sb0.g2;
import tq4.lf;

/* loaded from: classes9.dex */
public final class i0 extends ob3.a implements ik4.a {
    public long A;

    /* renamed from: d */
    public final String f280710d;

    /* renamed from: e */
    public final int f280711e;

    /* renamed from: f */
    public int f280712f;

    /* renamed from: g */
    public int f280713g;

    /* renamed from: h */
    public String f280714h;

    /* renamed from: i */
    public String f280715i;

    /* renamed from: m */
    public String f280716m;

    /* renamed from: n */
    public String f280717n;

    /* renamed from: o */
    public int f280718o;

    /* renamed from: p */
    public ScrollView f280719p;

    /* renamed from: q */
    public String f280720q;

    /* renamed from: r */
    public JSONArray f280721r;

    /* renamed from: s */
    public boolean f280722s;

    /* renamed from: t */
    public final Map f280723t;

    /* renamed from: u */
    public boolean f280724u;

    /* renamed from: v */
    public final e4 f280725v;

    /* renamed from: w */
    public boolean f280726w;

    /* renamed from: x */
    public String f280727x;

    /* renamed from: y */
    public long f280728y;

    /* renamed from: z */
    public long f280729z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f280710d = "FTSTeachViewUIC";
        this.f280711e = 800;
        this.f280714h = "";
        this.f280715i = "";
        this.f280716m = "";
        this.f280717n = "";
        this.f280720q = "";
        this.f280721r = new JSONArray();
        this.f280722s = true;
        this.f280723t = new LinkedHashMap();
        this.f280725v = new e4(new d0(this), true);
        this.f280727x = "";
    }

    public static void M3(i0 i0Var, int i16, String reqId, String str, String str2, int i17, Object obj) {
        String query = (i17 & 4) != 0 ? "" : str;
        String searchId = (i17 & 8) != 0 ? i0Var.f280715i : str2;
        i0Var.getClass();
        kotlin.jvm.internal.o.g(reqId, "reqId");
        kotlin.jvm.internal.o.g(query, "query");
        kotlin.jvm.internal.o.g(searchId, "searchId");
        int i18 = i0Var.f280712f;
        String str3 = i0Var.f280714h;
        e2.g(i16, i18, str3, str3, searchId, 0, false, reqId, true, query, "", i0Var.f280713g);
    }

    public final void I3() {
        ((LinkedHashMap) this.f280723t).clear();
        Bundle bundle = new Bundle();
        bundle.putString("recommendSearchQuery", "");
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.ui.tools.fts.MMFTSSearchTabWebViewUI");
        ((rd5.t0) rd5.t0.f344539d).B(new k4((MMFTSSearchTabWebViewUI) activity, bundle));
    }

    /* JADX WARN: Removed duplicated region for block: B:281:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x04c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void J3() {
        /*
            Method dump skipped, instructions count: 1252
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jk4.i0.J3():void");
    }

    public final String K3() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f280715i);
        sb6.append('-');
        sb6.append(System.currentTimeMillis());
        sb6.append('-');
        String strSubstring = String.valueOf(Math.random()).substring(2, 12);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        sb6.append(strSubstring);
        String string = sb6.toString();
        this.f280727x = string;
        return string;
    }

    public final void L3(String reqId, boolean z16) throws JSONException {
        JSONObject jSONObject;
        kotlin.jvm.internal.o.g(reqId, "reqId");
        String strT = ((g2) ((z0) bv4.n0.c(z0.class))).aa().t("websearch:FINDER_INNER_SEARCH_PERMANENT_KEY", "");
        kotlin.jvm.internal.o.d(strT);
        boolean z17 = strT.length() > 0;
        String str = this.f280710d;
        if (z17) {
            try {
                jSONObject = new JSONObject(strT);
            } catch (JSONException unused) {
                m2.e(str, "cache data is not jsonobject:%s", strT);
                try {
                    JSONArray jSONArray = new JSONArray(strT);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("data", jSONArray);
                    jSONObject2.put("searchID", "finderInnerSearch");
                    jSONObject = jSONObject2;
                } catch (JSONException unused2) {
                    m2.e(str, "cache data is not jsonarray:%s", strT);
                    jSONObject = null;
                }
            }
            JSONArray jSONArrayOptJSONArray = jSONObject != null ? jSONObject.optJSONArray("data") : null;
            if (jSONArrayOptJSONArray != null) {
                String strOptString = jSONObject.optString("searchID");
                kotlin.jvm.internal.o.f(strOptString, "optString(...)");
                this.f280715i = strOptString;
                d05.u uVar = d05.u.f207372a;
                ((n) uVar.b(getContext()).a(n.class)).J3(jSONArrayOptJSONArray, true);
                if (z16 || this.f280713g != 14) {
                    ((w) uVar.b(getContext()).a(w.class)).J3(null, true);
                } else {
                    ((w) uVar.b(getContext()).a(w.class)).J3(jSONArrayOptJSONArray, true);
                }
                if (this.f280713g == 14) {
                    ((r) uVar.b(getContext()).a(r.class)).I3(jSONArrayOptJSONArray, true);
                }
                ah0.v.V(new a0(this));
            }
        }
        m2.j(str, "yptest req step_" + reqId + '_' + hashCode(), null);
        this.f280716m = reqId;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strT2 = ((g2) ((z0) bv4.n0.c(z0.class))).aa().t("websearch:history14", "");
        if (strT2 != null) {
            ArrayList arrayList = new ArrayList();
            try {
                ys4.c.d(new JSONArray(strT2), new b0(arrayList));
            } catch (JSONException unused3) {
            }
            linkedHashMap.put("search_history", arrayList);
        }
        String strT3 = ((g2) ((z0) bv4.n0.c(z0.class))).aa().t("websearch:FINDER_REC_QUERY_PERMANENT_KEY", "");
        if (strT3 != null) {
            ArrayList arrayList2 = new ArrayList();
            try {
                ys4.c.d(new JSONArray(strT3), new c0(arrayList2));
            } catch (JSONException unused4) {
            }
            linkedHashMap.put("last_exposure_history", arrayList2);
        }
        linkedHashMap.put("dark_mode", Integer.valueOf(oj.C() ? 1 : 0));
        linkedHashMap.put("need_placeholder", Boolean.valueOf(this.f280722s));
        linkedHashMap.put("req_type", 0);
        linkedHashMap.put("referrer_feed_id", this.f280720q);
        linkedHashMap.put("video_play_history", this.f280721r);
        Map mapK = c1.k(new oh5.l("sessionId", this.f280714h), new oh5.l("guideInfo", new JSONObject(linkedHashMap).toString()), new oh5.l("ignoreCache", Boolean.TRUE), new oh5.l("isHomePage", 0), new oh5.l("requestId", this.f280716m), new oh5.l("requestType", 0), new oh5.l(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(this.f280712f)), new oh5.l("type", Integer.valueOf(this.f280713g)), new oh5.l("subType", 0), new oh5.l("webview_instance_id", Integer.valueOf(hashCode())));
        ((com.tencent.mm.plugin.websearch.d0) ((com.tencent.mm.plugin.websearch.t0) ((mh4.t0) bv4.n0.c(mh4.t0.class))).Ca()).getClass();
        ((com.tencent.mm.plugin.websearch.t0) bv4.n0.c(com.tencent.mm.plugin.websearch.t0.class)).Fa().f(mapK);
        M3(this, 203, this.f280716m, null, "", 4, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x0256  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void N3(jk4.z r22, long r23) {
        /*
            Method dump skipped, instructions count: 700
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jk4.i0.N3(jk4.z, long):void");
    }

    public final void O3(int i16, String itemInfo, String docInfo, boolean z16, Map extInfo) {
        kotlin.jvm.internal.o.g(itemInfo, "itemInfo");
        kotlin.jvm.internal.o.g(docInfo, "docInfo");
        kotlin.jvm.internal.o.g(extInfo, "extInfo");
        if (i16 <= 0) {
            return;
        }
        Map mapK = c1.k(new oh5.l("frontExposeId", Integer.valueOf(this.f280718o)));
        LinkedHashMap linkedHashMap = new LinkedHashMap(b1.c(extInfo.size()));
        for (Map.Entry entry : extInfo.entrySet()) {
            mapK.put((String) entry.getKey(), entry.getValue());
            linkedHashMap.put(oh5.f0.f319900a, entry.getValue());
        }
        Object[] objArr = new Object[17];
        objArr[0] = "";
        objArr[1] = this.f280714h;
        objArr[2] = this.f280715i;
        objArr[3] = "";
        objArr[4] = this.f280717n;
        objArr[5] = Long.valueOf(System.currentTimeMillis());
        objArr[6] = Integer.valueOf(i16);
        objArr[7] = itemInfo;
        objArr[8] = docInfo;
        objArr[9] = Integer.valueOf(o1.a(0));
        objArr[10] = Integer.valueOf(this.f280712f);
        objArr[11] = Integer.valueOf(this.f280713g);
        objArr[12] = 4;
        objArr[13] = eo.r0.b(new JSONObject(mapK).toString(), ProtocolPackage.ServerEncoding);
        objArr[14] = "";
        objArr[15] = z16 ? "1" : "0";
        objArr[16] = "";
        List listC = ph5.b0.c(new a(26897, ph5.n0.e0(ph5.c0.i(objArr), ",", null, null, 0, null, null, 62, null)));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("requestId", UUID.randomUUID().toString());
        linkedHashMap2.put("commReq", new JSONObject(c1.j(new oh5.l("cgiName", "MMDataReport"), new oh5.l("data", c1.j(new oh5.l("clientversion", Integer.valueOf(lf.f366626g)), new oh5.l(TPReportKeys.Common.COMMON_DEVICE_NAME, Integer.valueOf(lf.f366620a)), new oh5.l(oa.b.ITEM_LIST, listC.toString())))).toString()));
        ((com.tencent.mm.plugin.websearch.t0) ((mh4.t0) bv4.n0.c(mh4.t0.class))).Fa().a(linkedHashMap2);
    }

    public final void P3(int i16, String query, String str, Map extInfo) {
        kotlin.jvm.internal.o.g(query, "query");
        kotlin.jvm.internal.o.g(extInfo, "extInfo");
        if (getActivity() instanceof MMFTSSearchTabWebViewUI) {
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.ui.tools.fts.MMFTSSearchTabWebViewUI");
            String str2 = this.f280715i;
            String str3 = this.f280717n;
            Map mapR = c1.r(extInfo);
            mapR.put("clickId", this.f280727x);
            rd5.t0 t0Var = (rd5.t0) rd5.t0.f344539d;
            t0Var.B(new j4((MMFTSSearchTabWebViewUI) activity, query, mapR, i16, str2, str3, str));
            N3(z.f280798e, 0L);
        }
    }

    public final void Q3(int i16) {
        ScrollView scrollView = this.f280719p;
        if (scrollView != null) {
            scrollView.setVisibility(i16);
        }
        if (i16 != 8) {
            this.f280718o++;
            return;
        }
        ScrollView scrollView2 = this.f280719p;
        if (scrollView2 != null) {
            scrollView2.scrollTo(0, 0);
        }
        I3();
        this.f280725v.d();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws JSONException {
        boolean z16 = false;
        this.f280712f = getActivity().getIntent().getIntExtra("ftsbizscene", 0);
        this.f280713g = getActivity().getIntent().getIntExtra("ftsType", 0);
        String stringExtra = getActivity().getIntent().getStringExtra("sessionId");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f280714h = stringExtra;
        String stringExtra2 = getActivity().getIntent().getStringExtra("rawUrl");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        String strA = j0.a(stringExtra2, "pRequestId");
        String strA2 = j0.a(stringExtra2, "thirdExtParam");
        JSONObject jSONObject = strA2 != null ? new JSONObject(strA2) : null;
        String strOptString = jSONObject != null ? jSONObject.optString("referrer_feed_id") : null;
        this.f280720q = strOptString != null ? strOptString : "";
        JSONArray jSONArrayOptJSONArray = jSONObject != null ? jSONObject.optJSONArray("finderInfo") : null;
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        this.f280721r = jSONArrayOptJSONArray;
        ik4.z zVar = ik4.a0.f270615a;
        int iHashCode = hashCode();
        zVar.a().put(Integer.valueOf(iHashCode), new WeakReference(this));
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(iHashCode);
        objArr[1] = this;
        Collection collectionValues = zVar.a().values();
        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (((WeakReference) obj).get() != null) {
                arrayList.add(obj);
            }
        }
        objArr[2] = Integer.valueOf(arrayList.size());
        m2.j("MicroMsg.WebSearch.NativeHandler", "yptest setNativeHandler %d %s, size:%d", objArr);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.cg7);
        if (frameLayout != null) {
            float f16 = getActivity().getResources().getDisplayMetrics().density;
            View viewInflate = LayoutInflater.from(getActivity()).inflate(R.layout.dun, (ViewGroup) null);
            kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.widget.ScrollView");
            ScrollView scrollView = (ScrollView) viewInflate;
            frameLayout.addView(scrollView);
            scrollView.getViewTreeObserver().addOnScrollChangedListener(new e0(this));
            scrollView.getViewTreeObserver().addOnGlobalLayoutListener(new f0(this));
            scrollView.setOnTouchListener(new g0(this));
            this.f280719p = scrollView;
            if (strA != null) {
                if (strA.length() > 0) {
                    z16 = true;
                }
            }
            if (z16) {
                L3(strA, true);
                return;
            }
            L3(System.currentTimeMillis() + "_native", true);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        this.A = System.currentTimeMillis();
        this.f280725v.d();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() throws JSONException {
        if (this.A > 0) {
            N3(z.f280799f, System.currentTimeMillis() - this.A);
            this.A = 0L;
        }
        if (this.f280726w) {
            this.f280726w = false;
            ScrollView scrollView = this.f280719p;
            if (scrollView != null) {
                scrollView.scrollTo(0, 0);
            }
            L3(System.currentTimeMillis() + "_native", false);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        super.onStop();
        this.f280725v.d();
    }
}
