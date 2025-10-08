package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class d5 implements mx3.e0 {

    /* renamed from: a */
    public final /* synthetic */ String f155412a;

    /* renamed from: b */
    public final /* synthetic */ ImageView f155413b;

    /* renamed from: c */
    public final /* synthetic */ e5 f155414c;

    public d5(String str, ImageView imageView, e5 e5Var) {
        this.f155412a = str;
        this.f155413b = imageView;
        this.f155414c = e5Var;
    }

    @Override // mx3.e0
    public void b(String path) {
        ImageView imageView = this.f155413b;
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLinearBtnsLayout$initView$2");
        kotlin.jvm.internal.o.g(path, "path");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingPageFloatLinearBtnsLayout", "refreshView icon onDownloaded, path=".concat(path), null);
        try {
            BitmapDrawable bitmapDrawable = new BitmapDrawable(imageView.getResources(), com.tencent.mm.sdk.platformtools.x.F(path, null));
            e5 e5Var = this.f155414c;
            e5Var.getClass();
            SnsMethodCalculate.markStartTimeMs("getInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLinearBtnsLayout");
            SnsMethodCalculate.markEndTimeMs("getInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLinearBtnsLayout");
            String str = e5Var.f155428t.G;
            if (str == null) {
                str = "#000000";
            }
            y3.b.g(bitmapDrawable, Color.parseColor(str));
            imageView.setImageDrawable(bitmapDrawable);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageFloatLinearBtnsLayout", "refreshView icon download exp=" + th6, null);
        }
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLinearBtnsLayout$initView$2");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLinearBtnsLayout$initView$2");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLinearBtnsLayout$initView$2");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLinearBtnsLayout$initView$2");
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageFloatLinearBtnsLayout", "refreshView icon onDownloadError, url=" + this.f155412a, null);
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLinearBtnsLayout$initView$2");
    }
}
