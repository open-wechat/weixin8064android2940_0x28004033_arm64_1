package com.tencent.mm.plugin.finder.live.plugin;

import android.graphics.Bitmap;
import com.davemorrissey.labs.subscaleview.decoder.ImageDecodeResult;
import com.tencent.mm.ui.base.WxImageView;

/* loaded from: classes3.dex */
public final class e70 extends be0.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WxImageView f106477a;

    public e70(WxImageView wxImageView) {
        this.f106477a = wxImageView;
    }

    @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
    public void onImageLoadError(ImageDecodeResult result) {
        kotlin.jvm.internal.o.g(result, "result");
        com.tencent.mm.sdk.platformtools.m2.s("FinderLiveScreenShareWidget", "onImageLoadError, result:" + result, null);
    }

    @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
    public void onImageLoaded(Bitmap bitmap) {
        kotlin.jvm.internal.o.g(bitmap, "bitmap");
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        WxImageView wxImageView = this.f106477a;
        wxImageView.f64221h = width;
        wxImageView.f64222i = height;
        wxImageView.i();
    }

    @Override // be0.c, com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
    public void onPreviewLoadError(ImageDecodeResult result) {
        kotlin.jvm.internal.o.g(result, "result");
        result.toString();
    }

    @Override // be0.c, com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
    public void onTileLoadError(ImageDecodeResult result) {
        kotlin.jvm.internal.o.g(result, "result");
        com.tencent.mm.sdk.platformtools.m2.s("FinderLiveScreenShareWidget", "onTileLoadError, result:" + result, null);
    }
}
