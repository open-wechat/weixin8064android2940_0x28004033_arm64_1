package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import java.util.HashMap;

/* loaded from: classes.dex */
public class b7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f174893d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c7 f174894e;

    public b7(c7 c7Var, boolean z16) {
        this.f174894e = c7Var;
        this.f174893d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        tw4.u7.h(context, js4.m.a(context).getString(R.string.f46532yi));
        HashMap map = new HashMap();
        c7 c7Var = this.f174894e;
        g7 g7Var = c7Var.f174919a.f174951b;
        if (g7Var.f175027f) {
            map.put("sendChatType", Integer.valueOf(com.tencent.mm.storage.d3.E4(g7Var.f175024c) ? 2 : 1));
        }
        g7 g7Var2 = c7Var.f174919a.f174951b;
        g7Var2.f175028g.j5(g7Var2.f175023b, "send_app_msg:ok", map);
        ((PluginMessengerFoundation) bv4.n0.c(PluginMessengerFoundation.class)).da().g(c7Var.f174919a.f174951b.f175024c);
        StringBuilder sb6 = new StringBuilder("recent forward send result is ");
        sb6.append(this.f174893d);
        sb6.append(" sendChatType=");
        sb6.append(map.get("sendChatType") == null ? "NULL" : map.get("sendChatType"));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", sb6.toString(), null);
    }
}
