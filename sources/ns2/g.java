package ns2;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.R;
import com.tencent.mm.feature.lite.i;
import com.tencent.mm.plugin.fts.ui.FTSMainUI;
import com.tencent.mm.plugin.fts.ui.e3;
import com.tencent.mm.plugin.fts.ui.n0;
import com.tencent.mm.plugin.fts.ui.widget.n;
import com.tencent.mm.plugin.websearch.d1;
import com.tencent.mm.plugin.websearch.t0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import d05.z;
import ej.m;
import eo.r0;
import es2.p;
import hl.w;
import i40.d0;
import i40.g0;
import is2.k;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.o;
import mh4.d2;
import mh4.w0;
import oh5.h;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ps2.b0;
import rs2.b1;
import ws2.x;

/* loaded from: classes9.dex */
public final class g extends ob3.a {

    /* renamed from: p */
    public static final a f314029p = new a(null);

    /* renamed from: d */
    public final p10.b f314030d;

    /* renamed from: e */
    public n f314031e;

    /* renamed from: f */
    public String f314032f;

    /* renamed from: g */
    public int f314033g;

    /* renamed from: h */
    public boolean f314034h;

    /* renamed from: i */
    public boolean f314035i;

    /* renamed from: m */
    public boolean f314036m;

    /* renamed from: n */
    public String f314037n;

    /* renamed from: o */
    public final oh5.g f314038o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        Activity context = getContext();
        FTSMainUI fTSMainUI = context instanceof FTSMainUI ? (FTSMainUI) context : null;
        if (fTSMainUI != null) {
            e eVar = new e(this);
            n0 n0Var = fTSMainUI.f129582s1;
            ArrayList arrayList = (ArrayList) n0Var.f129812b;
            if (!arrayList.contains(eVar)) {
                arrayList.add(eVar);
            }
            f fVar = new f(this);
            ArrayList arrayList2 = (ArrayList) n0Var.f129812b;
            if (!arrayList2.contains(fVar)) {
                arrayList2.add(fVar);
            }
        }
        this.f314030d = new p10.b();
        this.f314032f = "";
        this.f314037n = "";
        this.f314038o = h.a(b.f314024d);
    }

    public static void I3(g gVar, Boolean bool, boolean z16, boolean z17, int i16, Object obj) {
        Object next;
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        if ((i16 & 4) != 0) {
            z17 = false;
        }
        Activity context = gVar.getContext();
        o.e(context, "null cannot be cast to non-null type com.tencent.mm.plugin.fts.ui.FTSMainUI");
        FTSMainUI fTSMainUI = (FTSMainUI) context;
        n nVar = gVar.f314031e;
        View view = null;
        Boolean boolValueOf = nVar != null ? Boolean.valueOf(nVar.f129963z) : null;
        if (bool == null || boolValueOf == null) {
            return;
        }
        if (z16 || z17) {
            List list = fTSMainUI.f129587x1.f129743q;
            o.d(list);
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((k) next).getType() == 256) {
                        break;
                    }
                }
            }
            x xVar = next instanceof x ? (x) next : null;
            if (xVar != null) {
                c cVar = new c(bool, boolValueOf);
                xVar.f416932v = cVar;
                b1 b1Var = xVar.f416931u;
                if (b1Var != null) {
                    cVar.invoke(b1Var);
                }
            }
        }
        if (!z16 || z17) {
            c1 c1VarA = z.f207384a.a(fTSMainUI).a(b0.class);
            o.f(c1VarA, "get(...)");
            b0 b0Var = (b0) c1VarA;
            if (!bool.booleanValue()) {
                w wVar = b0Var.f330518q;
                if (wVar != null) {
                    LinearLayout linearLayout = wVar.f263020c;
                    View view2 = wVar.f263018a;
                    if (linearLayout == null) {
                        wVar.f263020c = (LinearLayout) view2.findViewById(R.id.trr);
                    }
                    wVar.f263020c.setVisibility(0);
                    if (wVar.f263024g == null) {
                        wVar.f263024g = view2.findViewById(R.id.sro);
                    }
                    View view3 = wVar.f263024g;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(view3, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/hotsearch/uic/FTSRelevantSearchFooterUIC", "showRelevantSearchHeader", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view3.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view3, "com/tencent/mm/plugin/fts/ui/hotsearch/uic/FTSRelevantSearchFooterUIC", "showRelevantSearchHeader", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    return;
                }
                return;
            }
            if (boolValueOf.booleanValue()) {
                w wVar2 = b0Var.f330518q;
                if (wVar2 != null) {
                    if (wVar2.f263020c == null) {
                        wVar2.f263020c = (LinearLayout) wVar2.f263018a.findViewById(R.id.trr);
                    }
                    view = wVar2.f263020c;
                }
                if (view == null) {
                    return;
                }
                view.setVisibility(8);
                return;
            }
            w wVar3 = b0Var.f330518q;
            if (wVar3 != null) {
                if (wVar3.f263024g == null) {
                    wVar3.f263024g = wVar3.f263018a.findViewById(R.id.sro);
                }
                view = wVar3.f263024g;
            }
            if (view == null) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            View view4 = view;
            ie0.a.d(view4, arrayList2.toArray(), "com/tencent/mm/plugin/fts/ui/hotsearch/uic/FTSRelevantSearchFooterUIC", "hideTopDivideView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/fts/ui/hotsearch/uic/FTSRelevantSearchFooterUIC", "hideTopDivideView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public static final g M3(Context context) {
        return f314029p.a(context);
    }

    public final void J3(JSONObject extParams) throws JSONException {
        String strOptString;
        o.g(extParams, "extParams");
        try {
            JSONArray jSONArrayN3 = N3();
            int length = jSONArrayN3.length();
            int iOptInt = 0;
            int iOptInt2 = 0;
            for (int i16 = 0; i16 < length; i16++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayN3.optJSONObject(i16);
                if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("key")) != null) {
                    if (o.b(strOptString, "globalSearchDeepThink")) {
                        iOptInt = jSONObjectOptJSONObject.optInt("selected", 0);
                    } else if (o.b(strOptString, "globalSearchAskRealPeople")) {
                        iOptInt2 = jSONObjectOptJSONObject.optInt("selected", 0);
                    }
                }
            }
            int i17 = 1;
            extParams.put("isFromVoice", this.f314034h ? 1 : 0);
            extParams.put("isKeyboard", this.f314035i ? 1 : 0);
            extParams.put("uiStyle", R3() ? 2 : 1);
            extParams.put("isDeepThink", iOptInt);
            extParams.put("isAskRealPeople", iOptInt2);
            n nVar = this.f314031e;
            extParams.put("changeReason", nVar != null ? nVar.getSwitchModeType() : 0);
            extParams.put("actionType", this.f314036m ? 3216 : 3013);
            m mVar = (m) ((oh5.n) this.f314038o).getValue();
            if (mVar == null) {
                i17 = 0;
            } else if (mVar.f221733i) {
                i17 = 2;
            }
            extParams.put("yuanbao_user_state", i17);
            m2.j("MicroMsg.FTS.FTSVoiceAISearchViewHelper", "extInfo: " + extParams, null);
        } catch (JSONException e16) {
            m2.n("MicroMsg.FTS.FTSVoiceAISearchViewHelper", e16, "", new Object[0]);
        }
    }

    public final void K3(JSONObject extParams) throws JSONException {
        o.g(extParams, "extParams");
        try {
            ts2.h hVar = this.f314030d.f323649g;
            boolean z16 = hVar.f366810b;
            boolean z17 = hVar.f366811c;
            extParams.put("AIMergeSearch", hVar.f366809a);
            L3(extParams, z16, z17);
        } catch (JSONException e16) {
            m2.n("MicroMsg.FTS.FTSVoiceAISearchViewHelper", e16, "", new Object[0]);
        }
    }

    public final void L3(JSONObject jSONObject, boolean z16, boolean z17) throws JSONException {
        p10.b bVar = this.f314030d;
        try {
            jSONObject.put("hideSearchBar", z16);
            jSONObject.put("hideNavBar", z17);
            jSONObject.put("aiSearchPositionType", bVar.f323645c);
            jSONObject.put("aiSearchStyle", bVar.f323644b);
            jSONObject.put("webSearchStyle", bVar.a());
            jSONObject.put("localSearchQuery", this.f314032f);
            jSONObject.put("checkboxes", N3());
            jSONObject.put("keyboardHeight", this.f314033g);
            jSONObject.put("sessionId", String.valueOf(p.f223687c));
        } catch (JSONException e16) {
            m2.n("MicroMsg.FTS.FTSVoiceAISearchViewHelper", e16, "", new Object[0]);
        }
    }

    public final JSONArray N3() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        try {
            ArrayList arrayList = (ArrayList) this.f314030d.f323649g.f366812d;
            int size = arrayList.size();
            for (int i16 = 0; i16 < size; i16++) {
                ts2.g gVar = (ts2.g) arrayList.get(i16);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("key", gVar.f366806a);
                jSONObject.put(MimeTypes.BASE_TYPE_TEXT, gVar.f366807b);
                jSONObject.put("selected", gVar.f366808c ? 1 : 0);
                jSONArray.put(jSONObject);
            }
        } catch (JSONException e16) {
            m2.n("MicroMsg.FTS.FTSVoiceAISearchViewHelper", e16, "", new Object[0]);
        }
        return jSONArray;
    }

    public final boolean O3() {
        return this.f314030d.a() > 0 && e3.f();
    }

    public final String P3() throws JSONException, UnsupportedEncodingException {
        JSONObject jSONObject = new JSONObject();
        J3(jSONObject);
        String strB = r0.b(jSONObject.toString(), rv.f32703b);
        o.f(strB, "encode(...)");
        return strB;
    }

    public final JSONObject Q3() throws JSONException {
        p10.b bVar = this.f314030d;
        JSONObject jSONObject = new JSONObject();
        try {
            String strValueOf = String.valueOf(p.f223687c);
            String strValueOf2 = String.valueOf(p.f223688d);
            String strValueOf3 = String.valueOf(p.f223688d);
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("key", "webSearchStyle");
            jSONObject2.put("uintValue", bVar.a());
            jSONArray.put(jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("key", "keyboardHeight");
            jSONObject3.put("uintValue", this.f314033g);
            jSONArray.put(jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("key", "AIMergeSearch");
            jSONObject4.put("uintValue", bVar.f323649g.f366809a ? 1 : 0);
            jSONArray.put(jSONObject4);
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("key", "lastSessionID");
            jSONObject5.put("textValue", strValueOf);
            jSONArray.put(jSONObject5);
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.put("key", "lastSearchId");
            jSONObject6.put("textValue", strValueOf2);
            jSONArray.put(jSONObject6);
            JSONObject jSONObject7 = new JSONObject();
            jSONObject7.put("key", "lastRequestID");
            jSONObject7.put("textValue", strValueOf3);
            jSONArray.put(jSONObject7);
            jSONObject.put("extReqParams", jSONArray);
            jSONObject.put("checkboxes", N3());
        } catch (JSONException e16) {
            m2.n("MicroMsg.FTS.FTSVoiceAISearchViewHelper", e16, "", new Object[0]);
        }
        return jSONObject;
    }

    public final boolean R3() {
        if (!O3()) {
            return false;
        }
        n nVar = this.f314031e;
        return nVar != null && nVar.f129963z;
    }

    public final void S3(String hotword, int i16, int i17, String navBarParms, String extParams) throws JSONException {
        boolean zOptBoolean;
        boolean zOptBoolean2;
        JSONObject jSONObject;
        o.g(hotword, "hotword");
        o.g(navBarParms, "navBarParms");
        o.g(extParams, "extParams");
        try {
            JSONObject jSONObject2 = new JSONObject(navBarParms);
            zOptBoolean = jSONObject2.optBoolean("hideSearchBar", true);
            zOptBoolean2 = jSONObject2.optBoolean("hideNavBar", false);
            jSONObject = new JSONObject(extParams);
            if (!jSONObject.has("chatbot")) {
                jSONObject.put("chatbot", 1);
            }
        } catch (JSONException e16) {
            e = e16;
        }
        try {
            L3(jSONObject, zOptBoolean, zOptBoolean2);
            jSONObject.put("hideSearchInput", zOptBoolean);
            T3(hotword, i16, i17, zOptBoolean, zOptBoolean2, jSONObject);
        } catch (JSONException e17) {
            e = e17;
            m2.n("MicroMsg.FTS.FTSVoiceAISearchViewHelper", e, "", new Object[0]);
        }
    }

    public final void T3(String str, int i16, int i17, boolean z16, boolean z17, JSONObject extParams) {
        o.g(extParams, "extParams");
        try {
            d2 d2Var = new d2();
            d2Var.f305075a = a3.f181960a;
            d2Var.f305080f = true;
            d2Var.f305082h = true;
            d2Var.f305076b = i16;
            d2Var.f305077c = i17;
            d2Var.f305079e = String.valueOf(p.f223687c);
            d2Var.f305083i = z16;
            d2Var.f305084j = z17;
            d2Var.f305087m = R.color.c;
            d2Var.f305091q = str;
            d2Var.f305098x = extParams.toString();
            p10.d dVar = p10.d.f323658a;
            Map extParams2 = d2Var.f305081g;
            o.f(extParams2, "extParams");
            dVar.a(extParams2, extParams);
            ((d1) ((w0) bv4.n0.c(w0.class))).Ba(d2Var);
        } catch (Exception e16) {
            m2.n("MicroMsg.FTS.FTSVoiceAISearchViewHelper", e16, "", new Object[0]);
        }
    }

    public final void U3(Context context, String liteAppId, String liteAppPath, String liteAppQuery, String minVersion, boolean z16, long j16) {
        o.g(liteAppId, "liteAppId");
        o.g(liteAppPath, "liteAppPath");
        o.g(liteAppQuery, "liteAppQuery");
        o.g(minVersion, "minVersion");
        d0 d0Var = new d0();
        d0Var.f266620a = liteAppId;
        d0Var.f266622c = liteAppQuery;
        d0Var.f266621b = liteAppPath;
        d0Var.f266625f = minVersion;
        d0Var.f266623d = Boolean.valueOf(z16);
        d0Var.f266641v = j16;
        d0Var.f266626g = new Bundle();
        m2.j("MicroMsg.FTS.FTSVoiceAISearchViewHelper", "[aisearch] open liteapp:" + liteAppId + ",page:" + liteAppPath, null);
        ((i) ((g0) bv4.n0.c(g0.class))).de(context, d0Var, new d());
    }

    public final void V3(String text) {
        o.g(text, "text");
        m2.j("MicroMsg.FTS.FTSVoiceAISearchViewHelper", "[aisearch] setText ".concat(text), null);
        this.f314036m = true;
        this.f314037n = text;
        n nVar = this.f314031e;
        if (nVar != null) {
            nVar.setText(text);
        }
    }

    public final void W3(ph4.a actionId, ph4.b actionType) throws JSONException {
        o.g(actionId, "actionId");
        o.g(actionType, "actionType");
        String strValueOf = String.valueOf(p.f223687c);
        String strValueOf2 = String.valueOf(p.f223688d);
        String strValueOf3 = String.valueOf(p.f223688d);
        JSONObject jSONObject = new JSONObject();
        J3(jSONObject);
        ph4.c cVar = new ph4.c(actionId, actionType, strValueOf, strValueOf2, strValueOf3, 0, this.f314032f, "", "", "", false);
        String string = jSONObject.toString();
        o.f(string, "toString(...)");
        cVar.f327389n = string;
        ((t0) ((mh4.t0) bv4.n0.c(mh4.t0.class))).Fa().k(cVar.a());
    }
}
