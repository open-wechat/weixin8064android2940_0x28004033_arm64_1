package com.tencent.mm.plugin.sns.storage;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class k1 implements mx3.e0 {

    /* renamed from: a */
    public final /* synthetic */ String f156310a;

    public k1(String str) {
        this.f156310a = str;
    }

    @Override // mx3.e0
    public void b(String path) {
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.storage.PlayState$Companion$preload$1$1");
        kotlin.jvm.internal.o.g(path, "path");
        com.tencent.mm.sdk.platformtools.m2.j("PlayState", "onDownloaded tagIcon " + this.f156310a + "  path " + path, null);
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.storage.PlayState$Companion$preload$1$1");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.storage.PlayState$Companion$preload$1$1");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.storage.PlayState$Companion$preload$1$1");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.storage.PlayState$Companion$preload$1$1");
        com.tencent.mm.sdk.platformtools.m2.e("PlayState", "tagIcon " + this.f156310a + "  failed!", null);
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.storage.PlayState$Companion$preload$1$1");
    }
}
