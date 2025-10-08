package com.tencent.mm.ui.chatting.gallery;

import android.graphics.Bitmap;
import com.davemorrissey.labs.subscaleview.decoder.ImageDecodeResult;

/* loaded from: classes3.dex */
public class x1 implements be0.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f189513a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f189514b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ga f189515c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f189516d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w1 f189517e;

    public x1(w1 w1Var, String str, int i16, ga gaVar, com.tencent.mm.storage.i8 i8Var) {
        this.f189517e = w1Var;
        this.f189513a = str;
        this.f189514b = i16;
        this.f189515c = gaVar;
        this.f189516d = i8Var;
    }

    @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
    public void onImageLoadError(ImageDecodeResult imageDecodeResult) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryHolderImage", "BigImgOpt onImageLoadError errCode: %d, errMsg: %s", Integer.valueOf(imageDecodeResult.errCode), imageDecodeResult.errMsg);
        oa5.b.a(imageDecodeResult.errCode);
        String str = this.f189513a;
        ga gaVar = this.f189515c;
        int i16 = this.f189514b;
        w1 w1Var = this.f189517e;
        w1Var.getClass();
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryHolderImage", "tryLoadBitmap after big image load error, imgPath: %s", str);
            w1Var.H(gaVar, false, true);
            w1Var.f189467h.b(gaVar.C, str, i16);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ImageGalleryHolderImage", e16, "tryLoadBitmap exception", new Object[0]);
        }
        if (imageDecodeResult.errCode == 4) {
            w1.f189462r = false;
        }
    }

    @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
    public void onImageLoaded(Bitmap bitmap) {
        ga gaVar = this.f189515c;
        w1 w1Var = this.f189517e;
        if (bitmap != null && w1Var.f189467h != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryHolderImage", "onImageLoaded cache bitmap, cacheImagePath: %s", this.f189513a);
            n2 n2Var = w1Var.f189467h;
            int i16 = this.f189514b;
            if (i16 <= 0) {
                i16 = gaVar.f188953c;
            }
            n2Var.c(i16, bitmap);
        }
        w1Var.H(gaVar, true, false);
        if (w1Var.f189465f != null) {
            com.tencent.mm.storage.i8 i8Var = this.f189516d;
            ((y5) w1Var.f189465f).a(i8Var != null ? i8Var.getMsgId() : 0L, i8Var != null ? i8Var.V0() : "", gaVar.D, this.f189513a, bitmap);
        }
    }

    @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
    public void onPreviewLoadError(ImageDecodeResult imageDecodeResult) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryHolderImage", "BigImgOpt onPreviewLoadError errCode: %d, errMsg: %s", Integer.valueOf(imageDecodeResult.errCode), imageDecodeResult.errMsg);
    }

    @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
    public void onPreviewLoaded() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryHolderImage", "SubsamplingImageView onPreviewLoaded", null);
    }

    @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
    public void onPreviewReleased() {
    }

    @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
    public void onReady() {
    }

    @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
    public void onTileLoadError(ImageDecodeResult imageDecodeResult) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryHolderImage", "BigImgOpt onTileLoadError errCode: %d, errMsg: %s", Integer.valueOf(imageDecodeResult.errCode), imageDecodeResult.errMsg);
        this.f189517e.n(this.f189516d, this.f189515c, this.f189514b, 5);
    }
}
