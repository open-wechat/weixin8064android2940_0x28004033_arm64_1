package com.tencent.mm.plugin.appbrand;

import android.app.Activity;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUI;
import com.tencent.xweb.WebView;

/* loaded from: classes6.dex */
public final class c1 extends com.tencent.mm.app.i6 {
    @Override // com.tencent.mm.app.i6, com.tencent.mm.app.h6
    public void onActivityStarted(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        if ((activity instanceof AppBrandUI) && WebView.K0()) {
            com.tencent.mm.sdk.platformtools.r4.H("MicroMsg.AppBrandPersistentRuntimeConfig").putBoolean("KEY_XWEB_INSTALLED", com.tencent.xweb.z2.k(2003));
        }
    }
}
