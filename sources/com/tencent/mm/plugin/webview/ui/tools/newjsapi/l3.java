package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Intent;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.net.URLEncoder;
import java.util.HashMap;

/* loaded from: classes4.dex */
public final class l3 implements com.tencent.mm.ui.v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f176195d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ nt0.i2 f176196e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176197f;

    public l3(String str, nt0.i2 i2Var, gj4.j jVar) {
        this.f176195d = str;
        this.f176196e = i2Var;
        this.f176197f = jVar;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (i16 == n4.f176255e) {
            HashMap map = new HashMap(1);
            map.put("event", i17 != -1 ? i17 != 0 ? StateEvent.ProcessResult.FAILED : "canceled" : oa.b.SUCCESS);
            String str = this.f176195d;
            if (str != null) {
                gx3.t tVar = gx3.s.f256908a;
                if (tVar.f256909a != -1) {
                    ql3.f.INSTANCE.c(28358, 3, Integer.valueOf(tVar.f256909a), URLEncoder.encode(str));
                }
                tVar.f256909a = -1;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleMPPageAction", "shareExcerpts resultCode:" + i17 + " event:" + this.f176196e.b("event"), null);
            gj4.g gVar = this.f176197f.f247399d;
            kotlin.jvm.internal.o.e(gVar, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.jsapi.JsApiHandler");
            ((gj4.m) gVar).n("onShareEmbedExcerptEvent", map);
        }
    }
}
