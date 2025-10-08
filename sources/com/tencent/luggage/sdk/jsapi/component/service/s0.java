package com.tencent.luggage.sdk.jsapi.component.service;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import org.chromium.base.PathUtils;
import org.chromium.net.impl.CronetLibraryLoader;
import org.chromium.net.mm.CronetJsBinding;

/* loaded from: classes8.dex */
public class s0 {

    /* renamed from: a */
    public long f29031a = 0;

    /* renamed from: b */
    public ia1.a f29032b = null;

    /* renamed from: c */
    public AppBrandRuntime f29033c = null;

    /* renamed from: d */
    public final CronetJsBinding f29034d = new r0(this);

    static {
        eo.d0.o(CronetLibraryLoader.libraryName());
        PathUtils.setPrivateDirectoryPath(null, null, "WxaCronet", null);
    }
}
