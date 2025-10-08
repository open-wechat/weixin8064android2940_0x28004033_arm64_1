package com.tencent.mm.plugin.sns.storage;

import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.q84;

/* loaded from: classes4.dex */
public final class b1 {

    /* renamed from: a, reason: collision with root package name */
    public final q84 f156223a;

    @mx3.k1(resType = 5)
    private final AdClickActionInfo clickActionInfo;

    public b1(q84 media, AdClickActionInfo clickActionInfo) {
        kotlin.jvm.internal.o.g(media, "media");
        kotlin.jvm.internal.o.g(clickActionInfo, "clickActionInfo");
        this.f156223a = media;
        this.clickActionInfo = clickActionInfo;
    }

    public final AdClickActionInfo a() {
        SnsMethodCalculate.markStartTimeMs("getClickActionInfo", "com.tencent.mm.plugin.sns.storage.GridItemInfo");
        AdClickActionInfo adClickActionInfo = this.clickActionInfo;
        SnsMethodCalculate.markEndTimeMs("getClickActionInfo", "com.tencent.mm.plugin.sns.storage.GridItemInfo");
        return adClickActionInfo;
    }

    public final q84 b() {
        SnsMethodCalculate.markStartTimeMs("getMedia", "com.tencent.mm.plugin.sns.storage.GridItemInfo");
        SnsMethodCalculate.markEndTimeMs("getMedia", "com.tencent.mm.plugin.sns.storage.GridItemInfo");
        return this.f156223a;
    }
}
