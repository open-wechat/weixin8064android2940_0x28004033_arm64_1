package com.tencent.mm.plugin.aa.ui;

import android.graphics.Bitmap;
import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.ui.base.MultiTouchImageView;

/* loaded from: classes11.dex */
public class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MultiTouchImageView f68566d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AAImagPreviewUI f68567e;

    public r(AAImagPreviewUI aAImagPreviewUI, MultiTouchImageView multiTouchImageView) {
        this.f68567e = aAImagPreviewUI;
        this.f68566d = multiTouchImageView;
    }

    @Override // java.lang.Runnable
    public void run() {
        AAImagPreviewUI aAImagPreviewUI = this.f68567e;
        String str = aAImagPreviewUI.f68253h;
        MultiTouchImageView multiTouchImageView = this.f68566d;
        Bitmap bitmapH = com.tencent.mm.sdk.platformtools.x.H(str, multiTouchImageView.getWidth(), multiTouchImageView.getHeight());
        int orientationInDegree = Exif.fromFile(aAImagPreviewUI.f68253h).getOrientationInDegree();
        Bitmap bitmapS0 = com.tencent.mm.sdk.platformtools.x.s0(bitmapH, orientationInDegree);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PreviewHdHeadImg", "exifPath : %s degree : %d", aAImagPreviewUI.f68253h, Integer.valueOf(orientationInDegree));
        aAImagPreviewUI.L6(multiTouchImageView, bitmapS0);
    }
}
