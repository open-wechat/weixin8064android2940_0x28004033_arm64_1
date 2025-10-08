package com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.jsapi;

import android.content.Context;
import android.util.SparseArray;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.Map;

/* loaded from: classes6.dex */
public abstract class d {
    public static final void a(Context context, di5.l block) {
        kotlin.jvm.internal.o.g(block, "block");
        int iHashCode = block.hashCode();
        SparseArray sparseArray = a.f80700a;
        a.f80700a.put(block.hashCode(), block);
        if (a3.m()) {
            if (context == null) {
                context = a3.f181960a;
            }
            com.tencent.mm.plugin.appbrand.ipc.d.b(context, new ProxyRequest(iHashCode), null);
        } else {
            if (context == null) {
                context = a3.f181960a;
            }
            ProxyRequest proxyRequest = new ProxyRequest(iHashCode);
            Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
            AppBrandProcessProxyUI.N6(context, AppBrandProcessProxyUI.class, proxyRequest, null, null);
        }
    }
}
