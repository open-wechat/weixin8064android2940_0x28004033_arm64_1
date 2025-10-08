package com.tencent.mm.plugin.appbrand.jsapi;

import android.app.Activity;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class d {
    public static final void a(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        AddTagWhenFavRequest addTagWhenFavRequest = new AddTagWhenFavRequest();
        c cVar = c.f75639a;
        Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
        AppBrandProcessProxyUI.N6(activity, AppBrandProcessProxyUI.class, addTagWhenFavRequest, cVar, null);
    }
}
