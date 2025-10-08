package com.tencent.mm.plugin.webview.model;

import android.content.Context;
import android.content.Intent;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.util.Map;

/* loaded from: classes.dex */
public final class b implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f172740d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f172741e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f172742f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f172743g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Intent f172744h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f172745i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.d0 f172746m;

    public b(kotlin.jvm.internal.h0 h0Var, kotlin.jvm.internal.f0 f0Var, kotlin.jvm.internal.h0 h0Var2, kotlin.jvm.internal.f0 f0Var2, int i16, String str, Intent intent, Context context, kotlin.jvm.internal.d0 d0Var) {
        this.f172740d = h0Var;
        this.f172741e = f0Var;
        this.f172742f = h0Var2;
        this.f172743g = f0Var2;
        this.f172744h = intent;
        this.f172745i = context;
        this.f172746m = d0Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Map mapR = ph5.c1.r(((AISummarySearchLogic$ResponseWrapper) obj).f172695d);
        kotlin.jvm.internal.h0 h0Var = this.f172740d;
        String strB = (String) h0Var.f292782d;
        try {
            strB = eo.r0.b(strB, ProtocolPackage.ServerEncoding);
        } catch (Throwable unused) {
        }
        if (strB == null) {
            strB = "";
        }
        mapR.put("query", strB);
        tb0.u0 u0Var = (tb0.u0) bv4.n0.c(tb0.u0.class);
        kotlin.jvm.internal.f0 f0Var = this.f172741e;
        int i16 = f0Var.f292775d;
        ((sb0.e3) u0Var).getClass();
        String strF = mh4.l2.f(i16);
        kotlin.jvm.internal.o.d(strF);
        mapR.put("sessionId", strF);
        String strA = eo.r0.a((String) this.f172742f.f292782d);
        kotlin.jvm.internal.o.f(strA, "encode(...)");
        mapR.put("thirdExtParam", strA);
        mapR.put("isHalfScreen", "1");
        boolean z16 = this.f172743g.f292775d == 0;
        if (!z16) {
            Boolean bool = Boolean.TRUE;
            String strA2 = eo.r0.a(String.valueOf(yh.l0.a(ph5.c1.j(new oh5.l("hideNavBar", bool), new oh5.l("hideSearchBar", bool)))));
            kotlin.jvm.internal.o.f(strA2, "encode(...)");
            mapR.put("extParams", strA2);
        }
        String strF2 = ((com.tencent.mm.plugin.websearch.d0) ((com.tencent.mm.plugin.websearch.t0) ((mh4.t0) bv4.n0.c(mh4.t0.class))).Ca()).f(mh4.p0.MP, f0Var.f292775d, 0, strF, strF, (String) h0Var.f292782d, null, "");
        if (strF2 != null) {
            mapR.put("pRequestId", strF2);
        }
        String str = (String) h0Var.f292782d;
        Intent intent = this.f172744h;
        intent.putExtra("ftsQuery", str);
        intent.putExtra("sessionId", strF);
        ((sb0.e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
        intent.putExtra("rawUrl", mh4.l2.e(mapR, 0));
        intent.putExtra("ftsbizscene", f0Var.f292775d);
        intent.putExtra("key_search_icon_and_hint_fix_default", true);
        intent.putExtra("ftsInitToSearch", true);
        boolean z17 = !z16;
        intent.putExtra("hideSearchCancel", z17);
        intent.putExtra("hideSearchInput", z17);
        if (!z16) {
            intent.putExtra("key_back_btn_type", 2);
            intent.putExtra("hideSearchTitle", true);
        }
        ((xb0.p3) ((yb0.a3) bv4.n0.c(yb0.a3.class))).da(new yb0.n3(this.f172745i, intent, false, this.f172746m.f292773d, true, null, null, false, 224, null));
    }
}
