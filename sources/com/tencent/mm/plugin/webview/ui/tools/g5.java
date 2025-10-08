package com.tencent.mm.plugin.webview.ui.tools;

import android.os.Bundle;

/* loaded from: classes6.dex */
public class g5 implements com.tencent.mm.pluginsdk.ui.tools.b9 {

    /* renamed from: a */
    public final /* synthetic */ Boolean f174702a;

    /* renamed from: b */
    public final /* synthetic */ z4 f174703b;

    public g5(z4 z4Var, Boolean bool) {
        this.f174703b = z4Var;
        this.f174702a = bool;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.b9
    public void a(String str) {
        z4 z4Var = this.f174703b;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewLongClickHelper", "processImgSosoLogic share image to friend fail, imgPath is null", null);
            return;
        }
        Bundle bundle = new Bundle();
        try {
            bundle.putString("web_search_data_ui_image_path", str);
            if (com.tencent.mm.sdk.platformtools.x8.K0(z4Var.f177521i)) {
                z4Var.f177521i = z4Var.j();
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(z4Var.f177521i) || !(z4Var.f177521i.startsWith("http://mp.weixin.qq.com/s?") || z4Var.f177521i.startsWith("https://mp.weixin.qq.com/s?") || z4Var.f177521i.startsWith("http://mp.weixin.qq.com/s/") || z4Var.f177521i.startsWith("https://mp.weixin.qq.com/s/"))) {
                bundle.putInt("KWebSearchSendDataImagePath_from_source", 14);
            } else {
                bundle.putInt("KWebSearchSendDataImagePath_from_source", 11);
            }
            bundle.putBoolean("web_search_data_ui_image_path_use_circle_to_search", this.f174702a.booleanValue());
            bundle.putString("web_search_data_ui_image_path_origin_url", z4Var.f177521i);
            z4Var.f177527o.getController().A.Qe(53, bundle, z4Var.f177527o.getController().V());
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewLongClickHelper", "processImgSosoLogic RemoteException:%s", e16.getLocalizedMessage());
        }
    }
}
