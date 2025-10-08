package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Intent;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes6.dex */
public final class k3 implements com.tencent.mm.ui.v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f176167d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176168e;

    public k3(String str, gj4.j jVar) {
        this.f176167d = str;
        this.f176168e = jVar;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (i16 == n4.f176255e) {
            HashMap map = new HashMap(1);
            map.put("event", i17 != -1 ? i17 != 0 ? StateEvent.ProcessResult.FAILED : "canceled" : oa.b.SUCCESS);
            if (intent != null) {
                map.put("sendChatType", new oh5.u(n4.e(n4.f176254d, i17, intent)));
                ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("SendMsgUsernames");
                if (stringArrayListExtra != null && stringArrayListExtra.size() != 0) {
                    Iterator<String> it = stringArrayListExtra.iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        kotlin.jvm.internal.o.d(next);
                        boolean zY = wk5.n0.y(next, "@chatroom", false);
                        String str = this.f176167d;
                        if (zY) {
                            ql3.f.INSTANCE.c(28358, 2, next, str);
                        } else {
                            ql3.f.INSTANCE.c(28358, 1, next, str);
                        }
                    }
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleMPPageAction", "createHalfBottomMenu for sns resultCode:" + i17 + " event:" + map.get("event"), null);
            gj4.g gVar = this.f176168e.f247399d;
            kotlin.jvm.internal.o.e(gVar, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.jsapi.JsApiHandler");
            ((gj4.m) gVar).n("onShareEmbedExcerptEvent", map);
        }
    }
}
