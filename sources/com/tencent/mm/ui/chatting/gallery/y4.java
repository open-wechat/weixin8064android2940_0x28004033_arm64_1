package com.tencent.mm.ui.chatting.gallery;

import android.view.View;
import com.tencent.mm.ui.base.WxImageView;

/* loaded from: classes3.dex */
public class y4 implements tw4.a8 {

    /* renamed from: a */
    public final /* synthetic */ ImageGalleryUI f189543a;

    public y4(ImageGalleryUI imageGalleryUI) {
        this.f189543a = imageGalleryUI;
    }

    @Override // tw4.a8
    public void a(float f16, float f17) {
        boolean z16;
        ImageGalleryUI imageGalleryUI = this.f189543a;
        float height = 1.0f - (f17 / imageGalleryUI.f188665o.getHeight());
        float f18 = height <= 1.0f ? height : 1.0f;
        imageGalleryUI.f188705x3 = f18;
        imageGalleryUI.B3 = imageGalleryUI.B7(imageGalleryUI.f188641h, imageGalleryUI.f188665o);
        if (imageGalleryUI.B3 == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ImageGalleryUI", "runDragAnimation contentView is null !!", null);
            return;
        }
        if (f16 == 0.0f && f17 == 0.0f) {
            z16 = false;
            if (imageGalleryUI.e8() && imageGalleryUI.f188644h4) {
                try {
                    ga gaVarV = imageGalleryUI.f188641h.v();
                    gaVarV.d();
                    if (gaVarV.f188965o.getVisibility() == 8) {
                        ga gaVarV2 = imageGalleryUI.f188641h.v();
                        gaVarV2.d();
                        gaVarV2.f188965o.setVisibility(0);
                        imageGalleryUI.f188644h4 = false;
                        ((gb0.c) bv4.n0.c(gb0.c.class)).getClass();
                        ga gaVarV3 = imageGalleryUI.f188641h.v();
                        gaVarV3.d();
                        gaVarV3.f188965o.setVisibility(8);
                    }
                } catch (Exception unused) {
                }
            }
            if (imageGalleryUI.f188648i4) {
                imageGalleryUI.e9(false);
                imageGalleryUI.f188648i4 = false;
                t2.a(imageGalleryUI.Y2, new ImageGalleryUI$$c0());
            }
            if (imageGalleryUI.A3) {
                imageGalleryUI.A3 = false;
                imageGalleryUI.w8(2);
            }
        } else {
            if (Math.abs(f16) > 10.0f || Math.abs(f17) > 10.0f) {
                if (imageGalleryUI.e8()) {
                    try {
                        ga gaVarV4 = imageGalleryUI.f188641h.v();
                        gaVarV4.d();
                        if (gaVarV4.f188965o.getVisibility() == 0) {
                            ga gaVarV5 = imageGalleryUI.f188641h.v();
                            gaVarV5.d();
                            gaVarV5.f188965o.setVisibility(8);
                            imageGalleryUI.f188644h4 = true;
                        }
                    } catch (Exception unused2) {
                    }
                }
                if (imageGalleryUI.f188677r.getVisibility() == 0) {
                    imageGalleryUI.Z7();
                }
                imageGalleryUI.f188648i4 = true;
                t2.a(imageGalleryUI.Y2, new ImageGalleryUI$$c());
                if (!imageGalleryUI.A3) {
                    imageGalleryUI.A3 = true;
                    imageGalleryUI.w8(1);
                }
            }
            z16 = true;
        }
        imageGalleryUI.B3.setPivotX(imageGalleryUI.f188665o.getWidth() / 2);
        imageGalleryUI.B3.setPivotY(imageGalleryUI.f188665o.getHeight() / 2);
        imageGalleryUI.B3.setScaleX(f18);
        imageGalleryUI.B3.setScaleY(f18);
        imageGalleryUI.B3.setTranslationX(f16);
        imageGalleryUI.B3.setTranslationY(f17);
        imageGalleryUI.O1.setAlpha(f18);
        View view = imageGalleryUI.B3;
        if (view instanceof WxImageView) {
            ((WxImageView) view).setDrawFullSampleSizeBitmap(z16);
        }
    }

    @Override // tw4.a8
    public void b(float f16, float f17) {
        ImageGalleryUI imageGalleryUI = this.f189543a;
        imageGalleryUI.f188710y3 = (int) f16;
        imageGalleryUI.f188714z3 = (int) f17;
    }
}
