package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class fi implements zy0.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di f158572a;

    public fi(di diVar) {
        this.f158572a = diVar;
    }

    @Override // zy0.f
    public int a() {
        SnsMethodCalculate.markStartTimeMs("onGetViewMaxHeightLocation", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter$2");
        SnsMethodCalculate.markStartTimeMs("access$2000", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
        Context context = this.f158572a.f158377g;
        SnsMethodCalculate.markEndTimeMs("access$2000", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
        com.tencent.mm.ui.pg pgVarA = com.tencent.mm.ui.qg.a(context);
        SnsMethodCalculate.markEndTimeMs("onGetViewMaxHeightLocation", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter$2");
        return pgVarA.f196355b;
    }

    @Override // zy0.f
    public int b() {
        SnsMethodCalculate.markStartTimeMs("onGetLocationCallback", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter$2");
        SnsMethodCalculate.markEndTimeMs("onGetLocationCallback", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter$2");
        return 0;
    }
}
