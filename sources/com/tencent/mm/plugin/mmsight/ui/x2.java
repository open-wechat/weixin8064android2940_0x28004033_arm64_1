package com.tencent.mm.plugin.mmsight.ui;

import android.graphics.Bitmap;
import com.tencent.mm.modelcontrol.VideoTransPara;

/* loaded from: classes13.dex */
public class x2 implements de5.h {

    /* renamed from: d */
    public final /* synthetic */ z2 f140647d;

    public x2(z2 z2Var) {
        this.f140647d = z2Var;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "SightCaptureUI_edit_finish_save_new_thumb";
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        SightCaptureUI sightCaptureUI = this.f140647d.f140657a;
        int i17 = SightCaptureUI.H1;
        sightCaptureUI.getClass();
        try {
            Bitmap bitmapP = s63.d.p(sightCaptureUI.f140432n.getFilePath());
            if (bitmapP == null || sightCaptureUI.f140429i == null || Math.min(bitmapP.getWidth(), bitmapP.getHeight()) <= sightCaptureUI.f140429i.f66766t) {
                return;
            }
            int width = bitmapP.getWidth();
            int height = bitmapP.getHeight();
            VideoTransPara videoTransPara = sightCaptureUI.f140429i;
            int i18 = videoTransPara.f66766t;
            if (i18 <= 0) {
                i18 = videoTransPara.f66753d;
            }
            if (width < height) {
                i16 = (int) (height / ((width * 1.0f) / i18));
            } else {
                int i19 = i18;
                i18 = (int) (width / ((height * 1.0f) / i18));
                i16 = i19;
            }
            com.tencent.mm.sdk.platformtools.x.z0(Bitmap.createScaledBitmap(bitmapP, i18, i16, true), 60, Bitmap.CompressFormat.JPEG, sightCaptureUI.f140432n.b(), true);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SightCaptureUI", e16, "saveNewThumbAfterEdit error: %s", e16.getMessage());
        }
    }
}
