package com.tencent.mm.plugin.finder.webview;

import android.os.Bundle;
import android.os.RemoteException;
import com.tencent.mm.pluginsdk.ui.tools.b9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public class u0 implements b9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n1 f128732a;

    public u0(n1 n1Var) {
        this.f128732a = n1Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.b9
    public void a(String str) {
        n1 n1Var = this.f128732a;
        if (x8.K0(str)) {
            m2.s("MicroMsg.WebViewLongClickHelper", "processImgSosoLogic share image to friend fail, imgPath is null", null);
            return;
        }
        Bundle bundle = new Bundle();
        try {
            bundle.putString("web_search_data_ui_image_path", str);
            if (x8.K0(n1Var.f128706i)) {
                n1Var.f128706i = n1Var.f().getCurrentURL();
            }
            if (x8.K0(n1Var.f128706i) || !(n1Var.f128706i.startsWith("http://mp.weixin.qq.com/s?") || n1Var.f128706i.startsWith("https://mp.weixin.qq.com/s?") || n1Var.f128706i.startsWith("http://mp.weixin.qq.com/s/") || n1Var.f128706i.startsWith("https://mp.weixin.qq.com/s/"))) {
                bundle.putInt("KWebSearchSendDataImagePath_from_source", 14);
            } else {
                bundle.putInt("KWebSearchSendDataImagePath_from_source", 11);
            }
            n1Var.f().getInvoke().Qe(53, bundle, ((com.tencent.mm.plugin.webview.core.q0) n1Var.f().getWebViewController()).V());
        } catch (RemoteException e16) {
            m2.s("MicroMsg.WebViewLongClickHelper", "processImgSosoLogic RemoteException:%s", e16.getLocalizedMessage());
        }
    }
}
