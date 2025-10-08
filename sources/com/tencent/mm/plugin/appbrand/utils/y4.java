package com.tencent.mm.plugin.appbrand.utils;

import android.content.ComponentName;

/* loaded from: classes8.dex */
public final class y4 implements com.tencent.mm.plugin.appbrand.jsapi.nfc.e {

    /* renamed from: d */
    public static final y4 f85372d = new y4();

    public final void a(boolean z16) {
        try {
            com.tencent.mm.sdk.platformtools.a3.f181960a.getPackageManager().setComponentEnabledSetting(new ComponentName(com.tencent.mm.sdk.platformtools.a3.f181961b, "com.tencent.mm.plugin.nfc_open.ui.InnerNfcDispatchLogicUI"), z16 ? 1 : 2, 1);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrand.WeChatNFCLogic", e16, "toggleWeChatNFCLogicUI fail", new Object[0]);
        }
    }
}
