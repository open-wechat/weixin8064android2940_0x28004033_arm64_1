package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Intent;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class e4 implements com.tencent.mm.ui.v9 {

    /* renamed from: d */
    public final /* synthetic */ gj4.j f175947d;

    public e4(gj4.j jVar) {
        this.f175947d = jVar;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (i16 == n4.f176255e) {
            HashMap map = new HashMap(1);
            map.put("event", i17 != -1 ? i17 != 0 ? StateEvent.ProcessResult.FAILED : "canceled" : oa.b.SUCCESS);
            if (intent != null) {
                map.put("sendChatType", new oh5.u(n4.e(n4.f176254d, i17, intent)));
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleMPPageAction", "shareExcerpts resultCode:" + i17 + " event:" + map.get("event") + " sendChatType:" + map.get("sendChatType"), null);
            gj4.g gVar = this.f175947d.f247399d;
            kotlin.jvm.internal.o.e(gVar, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.jsapi.JsApiHandler");
            ((gj4.m) gVar).n("onShareEmbedExcerptEvent", map);
        }
    }
}
