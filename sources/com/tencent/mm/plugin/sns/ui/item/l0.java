package com.tencent.mm.plugin.sns.ui.item;

import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.ui.MaskImageView;
import com.tencent.mm.plugin.sns.ui.PhotosContent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class l0 implements mx3.e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PhotosContent f159455a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ADXml f159456b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f159457c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f159458d;

    public l0(o0 o0Var, PhotosContent photosContent, ADXml aDXml, View view) {
        this.f159458d = o0Var;
        this.f159455a = photosContent;
        this.f159456b = aDXml;
        this.f159457c = view;
    }

    @Override // mx3.e0
    public void b(String str) throws Throwable {
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ui.item.PhotoTimeLineItem$2");
        MaskImageView maskImageView = (MaskImageView) this.f159455a.findViewById(R.id.jdt);
        SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.item.PhotoTimeLineItem");
        o0 o0Var = this.f159458d;
        o0Var.f159482u = maskImageView;
        SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.item.PhotoTimeLineItem");
        if (o0.G(o0Var) != null) {
            o0.G(o0Var).setVisibility(0);
            o0.G(o0Var).setImageBitmap(com.tencent.mm.sdk.platformtools.x.F(str, null));
            ADXml aDXml = this.f159456b;
            float fO = mx3.z0.o(aDXml.adMediaIconWidth, 1, aDXml.adBasicRemWidth, aDXml.adBasicRootFontSize);
            float fO2 = mx3.z0.o(aDXml.adMediaIconHeight, 1, aDXml.adBasicRemWidth, aDXml.adBasicRootFontSize);
            float fO3 = mx3.z0.o(aDXml.adMediaIconPaddingRight, 1, aDXml.adBasicRemWidth, aDXml.adBasicRootFontSize);
            float fO4 = mx3.z0.o(aDXml.adMediaIconPaddingBottom, 1, aDXml.adBasicRemWidth, aDXml.adBasicRootFontSize);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) fO, (int) fO2);
            View view = this.f159457c;
            layoutParams.setMargins((int) ((view.getRight() - fO3) - fO), (int) ((view.getBottom() - fO4) - fO2), 0, 0);
            o0.G(o0Var).setLayoutParams(layoutParams);
        }
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ui.item.PhotoTimeLineItem$2");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ui.item.PhotoTimeLineItem$2");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ui.item.PhotoTimeLineItem$2");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ui.item.PhotoTimeLineItem$2");
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ui.item.PhotoTimeLineItem$2");
    }
}
