package com.tencent.mm.plugin.websearch;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.repairer.config.search.RepairerConfigAppSearchNewStyle;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragment;
import java.util.HashMap;
import java.util.Map;
import mh4.d2;
import mh4.e2;
import mh4.l2;
import org.json.JSONException;
import org.json.JSONStringer;

/* loaded from: classes9.dex */
public class b1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d2 f171469d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f171470e;

    public b1(d1 d1Var, d2 d2Var, Context context) {
        this.f171469d = d2Var;
        this.f171470e = context;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        if (!o1.g(0)) {
            m2.e("MicroMsg.WebSearch.StartWebSearchService", "fts h5 template not avail", null);
            return;
        }
        d2 d2Var = this.f171469d;
        int i16 = d2Var.f305076b;
        ((o10.u) ((q10.q) bv4.n0.c(q10.q.class))).getClass();
        String strK = es2.n.k(i16);
        int i17 = d2Var.f305077c;
        d2Var.getClass();
        Intent intentA = l2.a();
        intentA.putExtra("ftsbizscene", i16);
        intentA.putExtra("ftsType", i17);
        intentA.putExtra("key_change_search_icon", true);
        intentA.putExtra("key_search_icon_and_hint_fix_default", true);
        Map mapB = l2.b(i16, false, i17);
        HashMap map = (HashMap) mapB;
        map.put("sessionId", strK);
        map.put("subSessionId", strK);
        intentA.putExtra("sessionId", strK);
        intentA.putExtra("subSessionId", strK);
        if (d2Var.C || d2Var.D) {
            JSONStringer jSONStringer = new JSONStringer();
            try {
                jSONStringer.object();
                if (d2Var.D) {
                    jSONStringer.key("disableCommUseApp");
                    jSONStringer.value(true);
                }
                if (d2Var.C) {
                    jSONStringer.key("enableDarkBlueTheme");
                    jSONStringer.value(1L);
                }
                jSONStringer.endObject();
            } catch (JSONException e16) {
                m2.o("MicroMsg.WebSearch.StartWebSearchService", "", e16);
            }
            map.put("thirdExtParam", eo.r0.a(jSONStringer.toString()));
            m2.j("MicroMsg.WebSearch.StartWebSearchService", "thirdExtParam = " + eo.r0.a(jSONStringer.toString()), null);
        }
        String strE = l2.e(mapB, 0);
        intentA.putExtra("rawUrl", strE);
        m2.j("MicroMsg.WebSearch.StartWebSearchService", "startMiniSearchTabByTemplate , KRawUrl = " + strE, null);
        intentA.putExtra("key_load_js_without_delay", true);
        intentA.putExtra("ftsneedkeyboard", d2Var.A);
        intentA.putExtra("key_preload_biz", 4);
        intentA.putExtra("ftsForceShowDarkMode", false);
        intentA.putExtra(MMFragment.FLAG_OVERRIDE_ENTER_ANIMATION, R.anim.f34651bx);
        intentA.putExtra("MMActivity.OverrideExitAnimation", R.anim.by);
        if (i16 == 42 && qy1.d.g().c(new RepairerConfigAppSearchNewStyle()) == 1) {
            intentA.putExtra("key_back_and_clear_query", true);
        }
        boolean z16 = d2Var.C;
        Context context = this.f171470e;
        if (z16) {
            m2.j("MicroMsg.WebSearch.StartWebSearchService", "startMiniSearchTabByTemplate , KRawUrl = " + strE, null);
            oq4.l.j(context, "webview", ".ui.tools.fts.FTSWeAppSearchWebViewUI", intentA, null);
        } else {
            oq4.l.z(context, intentA, null);
        }
        if ((context instanceof Activity) && eo.h.b(16)) {
            ((Activity) context).overridePendingTransition(R.anim.f34651bx, R.anim.by);
        }
        e2.a(i16, strK, strK, false, d2Var.f305078d, i17, "", false, "");
    }
}
