package xb0;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.repairer.config.search.RepairerConfigWebSearchHalfScreenEnablePullDownClose;
import com.tencent.mm.ui.halfscreen.custom.MPWebSearchHomeHalfScreen;
import com.tencent.mm.ui.halfscreen.custom.WebSearchHomeHalfScreen;
import com.tencent.mm.ui.halfscreen.custom.WebSearchMoreHalfScreen;

@cv4.b
/* loaded from: classes9.dex */
public final class p3 extends bv4.w implements yb0.a3 {
    public void aa(Context context, Intent intent, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(intent, "intent");
        if (!z16) {
            oq4.l.y(context, intent);
            return;
        }
        if (z17) {
            d05.j0.a(intent, jk4.r0.class);
        } else {
            d05.j0.a(intent, jk4.q0.class);
        }
        boolean z18 = !z17 && qy1.d.g().c(new RepairerConfigWebSearchHalfScreenEnablePullDownClose()) == 1;
        j15.c cVar = new j15.c();
        cVar.d(intent);
        j15.d dVar = cVar.f276078a;
        dVar.f276079a = context;
        cVar.c(z18);
        cVar.e(true);
        if (com.tencent.mm.pluginsdk.model.t3.b()) {
            cVar.a("com.tencent.mm.plugin.webview.ui.tools.fts.MMFTSSOSHomeWebViewUI");
        } else {
            dVar.getClass();
            dVar.f276081c = "tools";
            cVar.a("com.tencent.mm.plugin.webview.ui.tools.fts.FTSSOSHomeWebViewUI");
        }
        if (z17) {
            cVar.b(WebSearchMoreHalfScreen.class);
        } else {
            cVar.b(WebSearchHomeHalfScreen.class);
        }
        cVar.f();
    }

    public int da(yb0.n3 params) {
        kotlin.jvm.internal.o.g(params, "params");
        Intent intent = params.f433553b;
        int iHashCode = intent.hashCode();
        if (params.f433554c) {
            d05.j0.a(intent, jk4.q0.class);
        } else if (params.f433556e) {
            d05.j0.a(intent, jk4.s0.class);
        }
        intent.putExtra("key_halfscreen_id", iHashCode);
        intent.putExtra("INTENT_KEY_HALFSCREEN_HEIGHT_RATIO", params.f433555d);
        intent.putExtra("INTENT_KEY_HALFSCREEN_ENABLE_DRAG", params.f433556e);
        intent.putExtra("INTENT_KEY_HALFSCREEN_TRANSPARENT_MASK", params.f433559h);
        if (params.f433556e) {
            kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
            m45.d.b(intent, "INTENT_KEY_HALFSCREEN_FULLSCREEN_LISTENER", new l3(params, c0Var, iHashCode), new m45.h());
            m45.d.b(intent, "INTENT_KEY_HALFSCREEN_VISIBLE_LISTENER", new m3(new kotlin.jvm.internal.c0(), c0Var, params), new m45.h());
            m45.d.b(intent, "INTENT_KEY_HALFSCREEN_STATUS_LISTENER", new n3(iHashCode), new m45.h());
        }
        w65.d dVar = params.f433557f;
        if (dVar != null) {
            m45.d.b(intent, "INTENT_KEY_HALFSCREEN_DRAWER_LISTENER", dVar, new m45.h());
        }
        j15.c cVar = new j15.c();
        cVar.d(intent);
        Context context = params.f433552a;
        j15.d dVar2 = cVar.f276078a;
        dVar2.f276079a = context;
        cVar.c(false);
        cVar.e(true);
        dVar2.f276080b = params.f433558g;
        if (com.tencent.mm.pluginsdk.model.t3.b()) {
            cVar.a("com.tencent.mm.plugin.webview.ui.tools.fts.MMFTSSOSHomeWebViewUI");
        } else {
            dVar2.getClass();
            dVar2.f276081c = "tools";
            cVar.a("com.tencent.mm.plugin.webview.ui.tools.fts.FTSSOSHomeWebViewUI");
        }
        cVar.b(MPWebSearchHomeHalfScreen.class);
        cVar.f();
        ((sb0.e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
        mh4.l2.p(1000, false, true, 0);
        return iHashCode;
    }

    public void fa(Context context, Intent intent, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(intent, "intent");
        if (!z16) {
            oq4.l.z(context, intent, null);
            return;
        }
        d05.j0.a(intent, jk4.r0.class);
        j15.c cVar = new j15.c();
        cVar.d(intent);
        j15.d dVar = cVar.f276078a;
        dVar.f276079a = context;
        cVar.e(true);
        if (com.tencent.mm.pluginsdk.model.t3.b()) {
            cVar.a("com.tencent.mm.plugin.webview.ui.tools.fts.MMFTSSearchTabWebViewUI");
        } else {
            dVar.getClass();
            dVar.f276081c = "tools";
            cVar.a("com.tencent.mm.plugin.webview.ui.tools.fts.FTSSearchTabWebViewUI");
        }
        cVar.b(WebSearchMoreHalfScreen.class);
        cVar.f();
    }

    public void ga(Context context, Intent intent, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(intent, "intent");
        if (!z16) {
            oq4.l.n(context, "webview", ".ui.tools.fts.MMFTSSearchTabWebViewUI", intent, i16);
            return;
        }
        d05.j0.a(intent, jk4.r0.class);
        j15.c cVar = new j15.c();
        cVar.d(intent);
        j15.d dVar = cVar.f276078a;
        dVar.f276079a = context;
        cVar.e(true);
        if (com.tencent.mm.pluginsdk.model.t3.b()) {
            cVar.a("com.tencent.mm.plugin.webview.ui.tools.fts.MMFTSSearchTabWebViewUI");
        } else {
            dVar.getClass();
            dVar.f276081c = "tools";
            cVar.a("com.tencent.mm.plugin.webview.ui.tools.fts.FTSSearchTabWebViewUI");
        }
        cVar.b(WebSearchMoreHalfScreen.class);
        cVar.g(i16);
    }
}
