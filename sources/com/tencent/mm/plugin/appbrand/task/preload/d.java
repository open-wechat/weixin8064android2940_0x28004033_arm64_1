package com.tencent.mm.plugin.appbrand.task.preload;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class d implements com.tencent.mm.ipcinvoker.r {
    public d(AppBrandBatchPreloadController appBrandBatchPreloadController) {
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        m2.j("MicroMsg.Predownload.AppBrandBatchPreloadController", "predownloadAllPackages success", null);
    }
}
