package com.tencent.mm.plugin.flash;

import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.flash.view.FaceFlashReflectMask;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;

/* loaded from: classes13.dex */
public class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ d0 f129020d;

    /* renamed from: e */
    public final /* synthetic */ FaceFlashPreviewLayout f129021e;

    public f(FaceFlashPreviewLayout faceFlashPreviewLayout, d0 d0Var) {
        this.f129021e = faceFlashPreviewLayout;
        this.f129020d = d0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        int iB;
        int iB2;
        FaceFlashPreviewLayout faceFlashPreviewLayout = this.f129021e;
        faceFlashPreviewLayout.f128823d.setVisibility(0);
        int iMin = Math.min(nk.b(faceFlashPreviewLayout.getContext()).x, nk.b(faceFlashPreviewLayout.getContext()).y);
        int i16 = nk.b(faceFlashPreviewLayout.getContext()).x;
        int i17 = nk.b(faceFlashPreviewLayout.getContext()).y;
        d0 d0Var = this.f129020d;
        if (i16 > i17) {
            iB2 = (int) (iMin * FaceFlashReflectMask.f129059q * 2.0f);
            iB = (int) (iB2 * d0Var.b());
        } else {
            iB = (int) (iMin * FaceFlashReflectMask.f129059q * 2.0f);
            iB2 = (int) (iB * d0Var.b());
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) faceFlashPreviewLayout.f128826g.getLayoutParams();
        layoutParams.width = iB;
        layoutParams.height = iB2;
        int i18 = (iB2 - iB) / 2;
        if (i18 < 0) {
            i18 = 0;
        }
        int circleMarginY = (int) faceFlashPreviewLayout.f128823d.getCircleMarginY();
        m2.j("MicroMsg.FaceFlashManager", "faceReflectMask.getCircleMarginY() >> %d", Integer.valueOf(circleMarginY));
        if (circleMarginY > 0) {
            layoutParams.topMargin = circleMarginY - i18;
        } else {
            layoutParams.topMargin = is4.a.h(faceFlashPreviewLayout.getContext(), R.dimen.wr) - i18;
        }
        faceFlashPreviewLayout.f128826g.setLayoutParams(layoutParams);
        faceFlashPreviewLayout.f128827h.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) faceFlashPreviewLayout.f128830n.getLayoutParams();
        layoutParams2.topMargin = (is4.a.h(faceFlashPreviewLayout.getContext(), R.dimen.wr) + (Math.min(iB, iB2) / 2)) - (faceFlashPreviewLayout.f128830n.getHeight() / 2);
        faceFlashPreviewLayout.f128830n.setLayoutParams(layoutParams2);
        if (faceFlashPreviewLayout.f128839w != YtSDKKitFramework.YtSDKKitFrameworkWorkMode.YT_FW_LIPREAD_TYPE) {
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) faceFlashPreviewLayout.f128832p.getLayoutParams();
            float f16 = (int) (iMin * FaceFlashReflectMask.f129059q * 2.0f);
            int i19 = (int) (0.85f * f16);
            layoutParams3.width = i19;
            layoutParams3.height = i19;
            if (circleMarginY > 0) {
                layoutParams3.topMargin = circleMarginY + (((int) (f16 * 0.14999998f)) / 2);
            } else {
                layoutParams3.topMargin = is4.a.h(faceFlashPreviewLayout.getContext(), R.dimen.wr) + (((int) (f16 * 0.14999998f)) / 2);
            }
            faceFlashPreviewLayout.f128832p.setLayoutParams(layoutParams3);
            faceFlashPreviewLayout.f128832p.setVisibility(0);
        }
    }
}
