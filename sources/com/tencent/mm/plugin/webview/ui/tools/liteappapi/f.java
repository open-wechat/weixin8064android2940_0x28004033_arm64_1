package com.tencent.mm.plugin.webview.ui.tools.liteappapi;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.plugin.lite.api.p;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import mh4.l2;
import org.json.JSONObject;
import sb0.e3;
import tb0.s0;
import tb0.u0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/liteappapi/f;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class f extends p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) {
        m2.j("MicroMsg.LiteAppJsApiPreloadWebSearchPage", "[preloadWebSearchPage] appId = " + str + ", data = " + jSONObject, null);
        ((e3) ((u0) n0.c(u0.class))).getClass();
        l2.o();
        s0 s0Var = (s0) n0.c(s0.class);
        Context contextC = c();
        o.f(contextC, "getContext(...)");
        ((j) s0Var).aa(contextC);
    }
}
