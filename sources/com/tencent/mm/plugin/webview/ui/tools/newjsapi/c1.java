package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.ClipData;
import android.content.ClipboardManager;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class c1 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final c1 f175909d = new c1();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        HashMap map = new HashMap();
        Object systemService = com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("clipboard");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ClipData primaryClip = ((ClipboardManager) systemService).getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            ClipData.Item itemAt = primaryClip.getItemAt(0);
            CharSequence text = itemAt.getText();
            if (text != null) {
                map.put("data", text);
            }
            String htmlText = itemAt.getHtmlText();
            if (htmlText != null) {
                map.put("htmlText", htmlText);
            }
        }
        ah0.v.V(new b1(env));
        env.f247399d.c(msg.f247558c, msg.f247564i + ":ok", map);
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 404;
    }

    @Override // gj4.q2
    public String c() {
        return x61.r.NAME;
    }
}
