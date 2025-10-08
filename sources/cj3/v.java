package cj3;

import android.view.View;
import com.tencent.mm.plugin.recordvideo.ui.WxCropOperationLayout;

/* loaded from: classes3.dex */
public final class v implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f24228d;

    /* renamed from: e */
    public final /* synthetic */ View f24229e;

    /* renamed from: f */
    public final /* synthetic */ WxCropOperationLayout f24230f;

    /* renamed from: g */
    public final /* synthetic */ float f24231g;

    /* renamed from: h */
    public final /* synthetic */ View f24232h;

    public v(int i16, View view, WxCropOperationLayout wxCropOperationLayout, float f16, View view2) {
        this.f24228d = i16;
        this.f24229e = view;
        this.f24230f = wxCropOperationLayout;
        this.f24231g = f16;
        this.f24232h = view2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m[] mVarArr = m.f24216d;
        float f16 = this.f24231g;
        WxCropOperationLayout wxCropOperationLayout = this.f24230f;
        View view = this.f24229e;
        int i16 = this.f24228d;
        if (i16 == 0) {
            view.setTranslationY(wxCropOperationLayout.getBoxRect().top + f16);
            view.setTranslationX(wxCropOperationLayout.getBoxRect().left + f16);
            return;
        }
        m[] mVarArr2 = m.f24216d;
        if (i16 == 1) {
            view.setTranslationY(wxCropOperationLayout.getBoxRect().top + f16);
            view.setTranslationX((wxCropOperationLayout.getBoxRect().right - f16) - view.getWidth());
            return;
        }
        m[] mVarArr3 = m.f24216d;
        View view2 = this.f24232h;
        if (i16 == 2) {
            view.setTranslationY((wxCropOperationLayout.getBoxRect().bottom - f16) - view2.getHeight());
            view.setTranslationX(wxCropOperationLayout.getBoxRect().left + f16);
            return;
        }
        m[] mVarArr4 = m.f24216d;
        if (i16 == 3) {
            view.setTranslationY((wxCropOperationLayout.getBoxRect().bottom - f16) - view2.getHeight());
            view.setTranslationX((wxCropOperationLayout.getBoxRect().right - f16) - view.getWidth());
            return;
        }
        m[] mVarArr5 = m.f24216d;
        if (i16 == 4) {
            view.setTranslationY((wxCropOperationLayout.getBoxRect().top - f16) - view2.getHeight());
            view.setTranslationX(wxCropOperationLayout.getBoxRect().left + f16);
            return;
        }
        m[] mVarArr6 = m.f24216d;
        if (i16 == 5) {
            view.setTranslationY((wxCropOperationLayout.getBoxRect().top - f16) - view2.getHeight());
            view.setTranslationX((wxCropOperationLayout.getBoxRect().right - f16) - view.getWidth());
            return;
        }
        m[] mVarArr7 = m.f24216d;
        if (i16 == 6) {
            view.setTranslationY(wxCropOperationLayout.getBoxRect().bottom + f16);
            view.setTranslationX(wxCropOperationLayout.getBoxRect().left + f16);
            return;
        }
        m[] mVarArr8 = m.f24216d;
        if (i16 == 7) {
            view.setTranslationY(wxCropOperationLayout.getBoxRect().bottom + f16);
            view.setTranslationX((wxCropOperationLayout.getBoxRect().right - f16) - view.getWidth());
        }
    }
}
