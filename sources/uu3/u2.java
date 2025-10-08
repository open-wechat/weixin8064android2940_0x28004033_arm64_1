package uu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class u2 implements mx3.e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f376037a;

    public u2(String str) {
        this.f376037a = str;
    }

    @Override // mx3.e0
    public void b(String path) {
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker$traversalObjAndPreload$2");
        kotlin.jvm.internal.o.g(path, "path");
        com.tencent.mm.sdk.platformtools.m2.j("DynamicView.DynamicInfoChecker", "onDownloaded urlDark " + this.f376037a + "  path " + path, null);
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker$traversalObjAndPreload$2");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker$traversalObjAndPreload$2");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker$traversalObjAndPreload$2");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker$traversalObjAndPreload$2");
        com.tencent.mm.sdk.platformtools.m2.e("DynamicView.DynamicInfoChecker", "urlDark download  failed!", null);
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker$traversalObjAndPreload$2");
    }
}
