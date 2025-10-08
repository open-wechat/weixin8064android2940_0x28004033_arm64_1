package wr3;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import mx3.e0;
import mx3.t0;

/* loaded from: classes4.dex */
public final class m implements e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageView f416815a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f416816b;

    public m(ImageView imageView, n nVar) {
        this.f416815a = imageView;
        this.f416816b = nVar;
    }

    @Override // mx3.e0
    public void b(String path) {
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.improve.base.elements.LinkViewElement$updateLinkIcon$4");
        kotlin.jvm.internal.o.g(path, "path");
        ImageView imageView = this.f416815a;
        Object tag = imageView != null ? imageView.getTag() : null;
        String str = tag instanceof String ? (String) tag : null;
        if (str == null) {
            str = "";
        }
        String strK = t0.k(str);
        String str2 = strK != null ? strK : "";
        if (x8.K0(path) || !kotlin.jvm.internal.o.b(path, str2)) {
            SnsMethodCalculate.markStartTimeMs("access$getTAG$p", "com.tencent.mm.plugin.sns.ad.improve.base.elements.LinkViewElement");
            String str3 = this.f416816b.f416821f;
            SnsMethodCalculate.markEndTimeMs("access$getTAG$p", "com.tencent.mm.plugin.sns.ad.improve.base.elements.LinkViewElement");
            m2.e(str3, "path changed", null);
            SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.improve.base.elements.LinkViewElement$updateLinkIcon$4");
            return;
        }
        Drawable drawableCreateFromPath = Drawable.createFromPath(path);
        if (drawableCreateFromPath != null && imageView != null) {
            imageView.setImageDrawable(drawableCreateFromPath);
        }
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.improve.base.elements.LinkViewElement$updateLinkIcon$4");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.improve.base.elements.LinkViewElement$updateLinkIcon$4");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.improve.base.elements.LinkViewElement$updateLinkIcon$4");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.improve.base.elements.LinkViewElement$updateLinkIcon$4");
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.improve.base.elements.LinkViewElement$updateLinkIcon$4");
    }
}
