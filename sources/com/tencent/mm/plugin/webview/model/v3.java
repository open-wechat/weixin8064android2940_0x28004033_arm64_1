package com.tencent.mm.plugin.webview.model;

import com.tencent.mm.autogen.events.WebViewKeyActionEvent;
import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes6.dex */
public final class v3 {
    public v3(kotlin.jvm.internal.i iVar) {
    }

    public final void a(vk4.a0 eventType) {
        kotlin.jvm.internal.o.g(eventType, "eventType");
        boolean zB = kotlin.jvm.internal.o.b(c4.f172775h, Boolean.TRUE);
        int i16 = eventType.f383979d;
        if (zB) {
            WebViewKeyActionEvent webViewKeyActionEvent = new WebViewKeyActionEvent();
            webViewKeyActionEvent.f52332g.f213976a = i16;
            webViewKeyActionEvent.e();
        } else {
            String PROCESS_TOOLS = z9.f182651c;
            kotlin.jvm.internal.o.f(PROCESS_TOOLS, "PROCESS_TOOLS");
            com.tencent.mm.ipcinvoker.f.a(PROCESS_TOOLS, new IPCInteger(i16), u3.f173076d, null);
        }
    }
}
