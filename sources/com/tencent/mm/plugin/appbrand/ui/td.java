package com.tencent.mm.plugin.appbrand.ui;

import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig;

/* loaded from: classes8.dex */
public abstract class td {
    public static void a(ImageView imageView) {
        String str = AppBrandGlobalSystemConfig.b().f72802x0.f72812m;
        int i16 = AppBrandGlobalSystemConfig.b().f72802x0.f72813n;
        int i17 = AppBrandGlobalSystemConfig.b().f72802x0.f72814o;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaFinancialLicenseIconApply", "applyLargeIcon w:%d, h:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        yd.b(imageView, R.drawable.d4z, str, i16, i17);
    }
}
