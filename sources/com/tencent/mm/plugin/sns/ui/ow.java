package com.tencent.mm.plugin.sns.ui;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class ow implements mx3.e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ qw f160158a;

    public ow(qw qwVar) {
        this.f160158a = qwVar;
    }

    @Override // mx3.e0
    public void b(String str) {
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ui.TimeLineAdView$2");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ui.TimeLineAdView$2");
            return;
        }
        Drawable drawableCreateFromPath = Drawable.createFromPath(str);
        if (drawableCreateFromPath != null) {
            SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
            ImageView imageView = this.f160158a.f160404h;
            SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
            imageView.setImageDrawable(drawableCreateFromPath);
        }
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ui.TimeLineAdView$2");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ui.TimeLineAdView$2");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ui.TimeLineAdView$2");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ui.TimeLineAdView$2");
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ui.TimeLineAdView$2");
    }
}
