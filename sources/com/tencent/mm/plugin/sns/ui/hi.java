package com.tencent.mm.plugin.sns.ui;

import android.content.res.Resources;
import android.graphics.Bitmap;
import com.davemorrissey.labs.subscaleview.decoder.ImageDecodeResult;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.q84;

/* loaded from: classes4.dex */
public class hi implements be0.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ji f158696a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q84 f158697b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f158698c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f158699d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f158700e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di f158701f;

    public hi(di diVar, ji jiVar, q84 q84Var, int i16, boolean z16, boolean z17) {
        this.f158701f = diVar;
        this.f158696a = jiVar;
        this.f158697b = q84Var;
        this.f158698c = i16;
        this.f158699d = z16;
        this.f158700e = z17;
    }

    @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
    public void onImageLoadError(ImageDecodeResult imageDecodeResult) throws Resources.NotFoundException, NumberFormatException {
        SnsMethodCalculate.markStartTimeMs("onImageLoadError", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter$4");
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsGalleryAdapter", "onImageLoadError, switch to multiTouchImageView", null);
        di diVar = this.f158701f;
        ji jiVar = this.f158696a;
        int i16 = this.f158698c;
        q84 q84Var = this.f158697b;
        boolean z16 = this.f158699d;
        boolean z17 = this.f158700e;
        SnsMethodCalculate.markStartTimeMs("access$2900", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
        diVar.t(jiVar, i16, q84Var, z16, z17, false);
        SnsMethodCalculate.markEndTimeMs("access$2900", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
        SnsMethodCalculate.markEndTimeMs("onImageLoadError", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter$4");
    }

    @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
    public void onImageLoaded(Bitmap bitmap) {
        SnsMethodCalculate.markStartTimeMs("onImageLoaded", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter$4");
        ji jiVar = this.f158696a;
        jiVar.f159586b.setVisibility(8);
        jiVar.f159587c.setVisibility(8);
        SnsInfoFlip.H(this.f158701f.f158385r).put(this.f158697b.f408099d, Boolean.TRUE);
        SnsMethodCalculate.markEndTimeMs("onImageLoaded", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter$4");
    }

    @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
    public void onPreviewLoadError(ImageDecodeResult imageDecodeResult) {
        SnsMethodCalculate.markStartTimeMs("onPreviewLoadError", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter$4");
        SnsMethodCalculate.markEndTimeMs("onPreviewLoadError", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter$4");
    }

    @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
    public void onPreviewLoaded() {
        SnsMethodCalculate.markStartTimeMs("onPreviewLoaded", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter$4");
        SnsMethodCalculate.markEndTimeMs("onPreviewLoaded", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter$4");
    }

    @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
    public void onPreviewReleased() {
        SnsMethodCalculate.markStartTimeMs("onPreviewReleased", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter$4");
        SnsMethodCalculate.markEndTimeMs("onPreviewReleased", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter$4");
    }

    @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
    public void onReady() {
        SnsMethodCalculate.markStartTimeMs("onReady", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter$4");
        SnsMethodCalculate.markEndTimeMs("onReady", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter$4");
    }

    @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
    public void onTileLoadError(ImageDecodeResult imageDecodeResult) {
        SnsMethodCalculate.markStartTimeMs("onTileLoadError", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter$4");
        SnsMethodCalculate.markEndTimeMs("onTileLoadError", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter$4");
    }
}
