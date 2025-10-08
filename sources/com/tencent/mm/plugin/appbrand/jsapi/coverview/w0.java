package com.tencent.mm.plugin.appbrand.jsapi.coverview;

import com.tencent.mm.ui.base.MultiTouchImageView;

/* loaded from: classes13.dex */
public class w0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MultiTouchImageView f76002d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ZoomImagePreviewer f76003e;

    public w0(ZoomImagePreviewer zoomImagePreviewer, MultiTouchImageView multiTouchImageView) {
        this.f76003e = zoomImagePreviewer;
        this.f76002d = multiTouchImageView;
    }

    @Override // java.lang.Runnable
    public void run() {
        ZoomImagePreviewer zoomImagePreviewer = this.f76003e;
        float f16 = zoomImagePreviewer.f75943r1;
        MultiTouchImageView multiTouchImageView = this.f76002d;
        if (f16 != multiTouchImageView.getOriginScale()) {
            multiTouchImageView.setOriginScale(zoomImagePreviewer.f75943r1);
            multiTouchImageView.u(zoomImagePreviewer.f75943r1);
            multiTouchImageView.h();
        }
    }
}
