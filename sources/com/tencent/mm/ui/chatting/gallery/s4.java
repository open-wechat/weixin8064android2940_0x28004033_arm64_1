package com.tencent.mm.ui.chatting.gallery;

import android.graphics.Rect;
import android.view.View;
import com.tencent.mm.plugin.thumbplayer.view.MMTextureView;
import com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerViewContainer;
import com.tencent.mm.pluginsdk.ui.tools.RedesignVideoPlayerSeekBar;

/* loaded from: classes3.dex */
public class s4 implements y45.k3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f189321a;

    public s4(ImageGalleryUI imageGalleryUI) {
        this.f189321a = imageGalleryUI;
    }

    @Override // y45.k3
    public void a() {
        ImageGalleryUI imageGalleryUI = this.f189321a;
        n0 n0Var = imageGalleryUI.f188641h;
        if (n0Var != null) {
            ga gaVarV = n0Var.v();
            gaVarV.d();
            if (gaVarV.f188964n.getVisibility() == 0) {
                wy4.q.f418211a.a(3, 2, imageGalleryUI.P1.getCurrentScale());
            } else {
                wy4.q.f418211a.a(2, 2, imageGalleryUI.P1.getCurrentScale());
            }
        }
    }

    @Override // y45.k3
    public void onDoubleTap(float f16, float f17) {
        ImageGalleryUI imageGalleryUI = this.f189321a;
        n0 n0Var = imageGalleryUI.f188641h;
        if (n0Var == null) {
            return;
        }
        if (n0Var.w() == null || !imageGalleryUI.f188641h.w().isVideo()) {
            if (imageGalleryUI.f188641h.w() == null || !imageGalleryUI.f188641h.w().L2()) {
                return;
            }
            imageGalleryUI.P1.setEnable(false);
            return;
        }
        imageGalleryUI.P1.setEnable(true);
        if (!imageGalleryUI.P1.getAddTouchView()) {
            ga gaVarV = imageGalleryUI.f188641h.v();
            gaVarV.d();
            if (gaVarV.f188966p instanceof ThumbPlayerViewContainer) {
                ga gaVarV2 = imageGalleryUI.f188641h.v();
                gaVarV2.d();
                View currentView = ((ThumbPlayerViewContainer) gaVarV2.f188966p).getCurrentView();
                if (currentView != null && (currentView instanceof MMTextureView)) {
                    ((MMTextureView) currentView).setInterceptDetach(true);
                    Rect rect = new Rect();
                    currentView.getGlobalVisibleRect(rect);
                    if (rect.bottom - rect.top > 0) {
                        imageGalleryUI.P1.setRealViewHeight(r1 - r3);
                        imageGalleryUI.P1.setViewRect(rect);
                    } else {
                        imageGalleryUI.P1.setRealViewHeight(0.0f);
                        imageGalleryUI.P1.getViewRect().setEmpty();
                    }
                }
            }
            imageGalleryUI.L7();
            RedesignVideoPlayerSeekBar redesignVideoPlayerSeekBar = imageGalleryUI.D1;
            if (redesignVideoPlayerSeekBar != null) {
                Rect rect2 = new Rect();
                redesignVideoPlayerSeekBar.getHitRect(rect2);
                imageGalleryUI.P1.setDisabledRect(rect2);
            }
            imageGalleryUI.P1.b(imageGalleryUI.f188641h.A(imageGalleryUI.f188665o.getCurrentItem()));
        }
        imageGalleryUI.P1.e(f16, f17);
    }
}
