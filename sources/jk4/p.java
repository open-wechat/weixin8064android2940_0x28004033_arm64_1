package jk4;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import mh4.l2;
import org.json.JSONObject;
import sb0.e3;
import xb0.p3;
import yb0.a3;

/* loaded from: classes9.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f280755d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f280756e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f280757f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f280758g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f280759h;

    public p(e eVar, r rVar, int i16, ViewGroup viewGroup, String str) {
        this.f280755d = eVar;
        this.f280756e = rVar;
        this.f280757f = i16;
        this.f280758g = viewGroup;
        this.f280759h = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws UnsupportedEncodingException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/fts/uic/FTSNativeTeachHotspotBoxUIC$updateHotspotBox$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        e eVar = this.f280755d;
        boolean z16 = eVar.f280697d.length() > 0;
        int i16 = this.f280757f;
        r rVar = this.f280756e;
        if (z16) {
            rVar.J3(3004, eVar, i16);
            String query = this.f280759h;
            String str = eVar.f280697d;
            int i17 = eVar.f280698e;
            ViewGroup viewGroup = this.f280758g;
            if (i17 == 0) {
                Context context = viewGroup.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                d05.z zVar = d05.z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                c1 c1VarA = zVar.a((AppCompatActivity) context).a(i0.class);
                kotlin.jvm.internal.o.f(c1VarA, "get(...)");
                d dVar = rVar.f280764f;
                kotlin.jvm.internal.o.d(dVar);
                ((i0) c1VarA).P3(dVar.f280689c, query, str, ph5.q0.f327432d);
            } else {
                Context context2 = viewGroup.getContext();
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                d05.z zVar2 = d05.z.f207384a;
                if (!(context2 instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                i0 i0Var = (i0) zVar2.a((AppCompatActivity) context2).a(i0.class);
                d dVar2 = rVar.f280764f;
                kotlin.jvm.internal.o.d(dVar2);
                i0Var.getClass();
                kotlin.jvm.internal.o.g(query, "query");
                StringBuilder sb6 = new StringBuilder("openSearchWebview:");
                sb6.append(query);
                sb6.append('|');
                int i18 = dVar2.f280689c;
                sb6.append(i18);
                sb6.append('|');
                sb6.append(str);
                m2.j(i0Var.f280710d, sb6.toString(), null);
                oh5.l lVar = new oh5.l("crossExtReqParams", ph5.c0.i(ph5.c1.j(new oh5.l("key", "parentSearchID"), new oh5.l("textValue", i18 + ':' + i0Var.f280715i + ':' + query + ':' + i0Var.f280717n)), ph5.c1.j(new oh5.l("key", "mixerCommonContext"), new oh5.l("textValue", str))));
                Boolean bool = Boolean.TRUE;
                String strB = eo.r0.b(new JSONObject(ph5.c1.j(lVar, new oh5.l("isFromS1S", bool), new oh5.l("subType", 0), new oh5.l("forbidHistoryUtilChangeQuery", query), new oh5.l("isSecondarySearch", bool), new oh5.l("webCanCloseWhenClearInput", bool))).toString(), ProtocolPackage.ServerEncoding);
                ((e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
                Intent intentA = l2.a();
                intentA.putExtra("key_load_js_without_delay", true);
                intentA.putExtra("ftsQuery", query);
                intentA.putExtra("ftsType", i0Var.f280713g);
                intentA.putExtra("ftsbizscene", i0Var.f280712f);
                intentA.putExtra("ftsismorebutton", false);
                intentA.putExtra("ftsisshowcancel", true);
                Map mapC = l2.c(i0Var.f280712f, false, i0Var.f280713g, strB);
                HashMap map = (HashMap) mapC;
                map.put("query", eo.r0.b(query, ProtocolPackage.ServerEncoding));
                map.put("searchId", i0Var.f280715i);
                map.put("isHomePage", String.valueOf(0));
                map.put("isSug", "1");
                if (i0Var.f280714h.length() > 0) {
                    map.put("sessionId", i0Var.f280714h);
                    intentA.putExtra("sessionId", i0Var.f280714h);
                }
                String strF = l2.f(i0Var.f280712f);
                map.put("subSessionId", strF);
                intentA.putExtra("subSessionId", strF);
                intentA.putExtra("rawUrl", l2.e(mapC, 0));
                intentA.putExtra("key_change_search_icon", true);
                intentA.putExtra("key_search_icon_and_hint_fix_default", true);
                ((p3) ((a3) bv4.n0.c(a3.class))).ga(i0Var.getContext(), intentA, i0Var.f280711e, false);
                i0Var.I3();
                i0Var.N3(z.f280798e, 0L);
                i0Var.f280726w = true;
            }
        } else {
            rVar.J3(3009, eVar, i16);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/fts/uic/FTSNativeTeachHotspotBoxUIC$updateHotspotBox$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
