package com.tencent.mm.plugin.webview.ui.tools.floatball;

import android.content.res.Configuration;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.websearch.d1;
import com.tencent.mm.plugin.webview.core.c3;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tinker.entry.ApplicationLike;
import java.lang.ref.SoftReference;
import java.util.LinkedHashMap;
import java.util.Map;
import mh4.d2;
import mh4.l2;
import mh4.w0;
import org.json.JSONException;
import org.json.JSONObject;
import sb0.e3;
import tb0.u0;

/* loaded from: classes6.dex */
public final class g extends zh1.h0 implements sg0.q {
    @Override // sg0.q
    public void Df(ApplicationLike applicationLike, Configuration configuration) {
    }

    @Override // sg0.q
    public void H3(ApplicationLike applicationLike, int i16) {
        boolean z16;
        k kVar = k.f174155a;
        m2.s("MicroMsg.SearchFloatBallMgr", "clearCacheWebViewController", null);
        LinkedHashMap linkedHashMap = k.f174156b;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            oh5.o oVar = (oh5.o) ((SoftReference) entry.getValue()).get();
            if (oVar != null) {
                k kVar2 = k.f174155a;
                c3 c3Var = (c3) oVar.f319915d;
                if (c3Var != null && (z16 = c3Var.K) && z16) {
                    c3Var.y1();
                }
            }
        }
        linkedHashMap.clear();
    }

    @Override // sg0.q
    public void H4(ApplicationLike applicationLike) {
    }

    @Override // zh1.a0
    public void k0(BallInfo ballInfo) throws JSONException {
        Bundle bundle = ballInfo != null ? ballInfo.G : null;
        if (bundle == null) {
            return;
        }
        d2 d2Var = new d2();
        d2Var.f305080f = bundle.getBoolean("isHomePage");
        d2Var.f305076b = bundle.getInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        d2Var.f305077c = bundle.getInt("type", 0);
        u0 u0Var = (u0) n0.c(u0.class);
        int i16 = d2Var.f305076b;
        ((e3) u0Var).getClass();
        d2Var.f305079e = l2.f(i16);
        d2Var.f305075a = a3.f181960a;
        d2Var.f305082h = true;
        d2Var.E = ballInfo.f87637g;
        JSONObject jSONObject = new JSONObject(bundle.getString("extParams", "{}"));
        String string = bundle.getString("navBarParams");
        if (string != null) {
            JSONObject jSONObject2 = new JSONObject(string);
            d2Var.f305091q = jSONObject2.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            d2Var.f305084j = jSONObject2.optBoolean("hideNavBar");
            boolean zOptBoolean = jSONObject2.optBoolean("hideSearchBar");
            d2Var.f305083i = zOptBoolean;
            if (zOptBoolean) {
                d2Var.f305087m = R.color.f35332c;
            }
            jSONObject.put("hideNavBar", d2Var.f305084j);
            jSONObject.put("hideSearchInput", d2Var.f305083i);
        }
        d2Var.f305081g = zs4.b.e(jSONObject, f.f174141d);
        ((d1) ((w0) n0.c(w0.class))).Ba(d2Var);
    }

    @Override // sg0.q
    public void pc(ApplicationLike applicationLike) {
    }

    @Override // zh1.a0
    public void w0(BallInfo ballInfo) {
        k kVar = k.f174155a;
        if (ballInfo == null) {
            return;
        }
        String key = ballInfo.f87637g;
        kotlin.jvm.internal.o.f(key, "key");
        kVar.c(key);
    }
}
