package com.tencent.mm.plugin.appbrand.task;

import com.tencent.luggage.sdk.processes.LuggageServiceType;
import com.tencent.mm.plugin.appbrand.backgroundrunning.service.AppBrandForegroundNotificationService4MM;
import com.tencent.mm.plugin.appbrand.keepalive.AppBrandKeepAliveService4MM;
import com.tencent.mm.plugin.appbrand.loading.AppBrandProcessTriggerService4MM;
import com.tencent.mm.plugin.appbrand.ui.AppBrandPluginUI4MM;
import com.tencent.mm.plugin.appbrand.ui.AppBrandPreLoadingUI;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUI4MM;

/* loaded from: classes8.dex */
public final class m extends j {
    public m() {
        super(AppBrandUI4MM.class, AppBrandPluginUI4MM.class, AppBrandKeepAliveService4MM.class, AppBrandForegroundNotificationService4MM.class, AppBrandProcessTriggerService4MM.class, AppBrandPreLoadingUI.class);
        LuggageServiceType.f29141d.getClass();
        t(null);
    }
}
