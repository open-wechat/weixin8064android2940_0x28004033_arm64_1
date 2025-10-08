package com.tencent.mm.plugin.sns.ui.item;

import android.graphics.Bitmap;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import mt3.m1;

/* loaded from: classes4.dex */
public class e implements mx3.e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseTimeLineItem.BaseViewHolder f159428a;

    public e(BaseTimeLineItem baseTimeLineItem, BaseTimeLineItem.BaseViewHolder baseViewHolder) {
        this.f159428a = baseViewHolder;
    }

    @Override // mx3.e0
    public void b(String str) {
        Bitmap bitmapC;
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$5");
        m2.j("MicroMsg.BaseTimeLineItem", "download img %s", str);
        BaseTimeLineItem.BaseViewHolder baseViewHolder = this.f159428a;
        String str2 = (String) baseViewHolder.f159372j.getTag(R.id.nae);
        if (!x8.N0(str2, str) && str.equals(mx3.t0.l("adId", str2)) && (bitmapC = m1.f306743c.c(str)) != null) {
            baseViewHolder.f159372j.setImageBitmap(bitmapC);
        }
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$5");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$5");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$5");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$5");
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$5");
    }
}
