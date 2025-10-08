package com.tencent.mm.ui.chatting.gallery;

import android.content.res.Resources;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.tools.RedesignVideoPlayerSeekBar;
import com.tencent.mm.pluginsdk.ui.tools.RedesignVideoPlayerSeekBarWithAnimation;
import com.tencent.mm.ui.nk;

/* loaded from: classes3.dex */
public class r7 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f189302d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f189303e;

    public r7(ImageGalleryUI imageGalleryUI, View view) {
        this.f189303e = imageGalleryUI;
        this.f189302d = view;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() throws Resources.NotFoundException {
        int i16;
        this.f189302d.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        ImageGalleryUI imageGalleryUI = this.f189303e;
        if (imageGalleryUI.isFinishing() || imageGalleryUI.isDestroyed() || imageGalleryUI.N1) {
            return;
        }
        int iB = is4.a.B(imageGalleryUI);
        int iK = is4.a.k(imageGalleryUI);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "handleHorizontalUI width = %d, height = %d", Integer.valueOf(iB), Integer.valueOf(iK));
        if ((iB <= iK && imageGalleryUI.o8(imageGalleryUI)) || (eo.h.c(24) && imageGalleryUI.isInMultiWindowMode())) {
            ImageGalleryUI.O6(imageGalleryUI);
            return;
        }
        t2 t2Var = imageGalleryUI.Y2;
        if (t2Var != null) {
            t2Var.f189355f = false;
            SparseArray sparseArray = t2Var.f189351b;
            int size = sparseArray.size();
            for (int i17 = 0; i17 < size; i17++) {
                sparseArray.keyAt(i17);
                ((h3) sparseArray.valueAt(i17)).g();
            }
            return;
        }
        int iC = nk.c(imageGalleryUI);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "%d handleHorizontalUI image gallery ui isNavigationBarTint %b navBarHeight %d", Integer.valueOf(imageGalleryUI.hashCode()), Boolean.valueOf(imageGalleryUI.f188685t), Integer.valueOf(iC));
        View view = imageGalleryUI.T3;
        if (view != null) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
            layoutParams.setMargins(layoutParams.leftMargin, layoutParams.topMargin, iC, 0);
            imageGalleryUI.T3.setLayoutParams(layoutParams);
        }
        int iF = is4.a.f(imageGalleryUI, R.dimen.f36550dv);
        int iF2 = is4.a.f(imageGalleryUI, R.dimen.f36511cs);
        int iF3 = is4.a.f(imageGalleryUI, R.dimen.f36490c9);
        int iF4 = is4.a.f(imageGalleryUI, R.dimen.f36543dn);
        int iF5 = is4.a.f(imageGalleryUI, R.dimen.f36543dn);
        is4.a.f(imageGalleryUI, R.dimen.f36490c9);
        imageGalleryUI.M7();
        int id6 = imageGalleryUI.G1.getId();
        int iF6 = is4.a.f(imageGalleryUI, R.dimen.f36506cn);
        int i18 = iF * 3;
        int iMax = Math.max(iC - i18, 0);
        int i19 = iF * 2;
        is4.a.f(imageGalleryUI, R.dimen.f36490c9);
        boolean zI = w9.I();
        if (zI) {
            iF6 = 0;
            i16 = 12;
        } else {
            i16 = 15;
        }
        imageGalleryUI.f188677r.setPadding(iF5, i19, iF5, i19);
        imageGalleryUI.f188622b4.setPadding(iF5, iF, iF5, iF);
        imageGalleryUI.C = iF3;
        imageGalleryUI.D = iMax + iF4;
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) imageGalleryUI.K.getLayoutParams();
        layoutParams2.removeRule(3);
        if (zI) {
            layoutParams2.setMargins(0, 0, 0, 0);
            layoutParams2.addRule(12);
        } else {
            layoutParams2.setMargins(0, iF2, 0, iF2);
            layoutParams2.addRule(15);
        }
        imageGalleryUI.K.setLayoutParams(layoutParams2);
        imageGalleryUI.M7();
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) imageGalleryUI.G1.getLayoutParams();
        layoutParams3.setMargins(0, 0, 0, 0);
        layoutParams3.removeRule(3);
        layoutParams3.addRule(2, R.id.d2y);
        imageGalleryUI.M7();
        imageGalleryUI.G1.setLayoutParams(layoutParams3);
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) imageGalleryUI.R.getLayoutParams();
        layoutParams4.removeRule(3);
        layoutParams4.setMargins(iF3, iF2, 0, iF6);
        int i26 = i16;
        layoutParams4.addRule(i26);
        imageGalleryUI.R.setLayoutParams(layoutParams4);
        RelativeLayout.LayoutParams layoutParams5 = (RelativeLayout.LayoutParams) imageGalleryUI.M.getLayoutParams();
        layoutParams5.removeRule(3);
        layoutParams5.setMargins(0, iF2, 0, iF6);
        layoutParams5.addRule(i26);
        imageGalleryUI.M.setLayoutParams(layoutParams5);
        RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) imageGalleryUI.V.getLayoutParams();
        if (zI) {
            if (Math.round(imageGalleryUI.V.getTextSize()) == 0) {
                imageGalleryUI.getResources().getDimensionPixelSize(R.dimen.f36491ca);
            }
            layoutParams6.setMargins(0, 0, 0, 0);
            layoutParams6.removeRule(3);
            layoutParams6.addRule(12);
            imageGalleryUI.V.setPadding(0, 0, 0, 0);
        } else {
            layoutParams6.setMargins(0, i19, iF4, 0);
        }
        imageGalleryUI.V.setLayoutParams(layoutParams6);
        RelativeLayout.LayoutParams layoutParams7 = (RelativeLayout.LayoutParams) imageGalleryUI.N.getLayoutParams();
        layoutParams7.removeRule(3);
        layoutParams7.setMargins(0, iF2, 0, iF6);
        layoutParams7.addRule(i26);
        imageGalleryUI.N.setLayoutParams(layoutParams7);
        RelativeLayout.LayoutParams layoutParams8 = (RelativeLayout.LayoutParams) imageGalleryUI.Q.getLayoutParams();
        layoutParams8.removeRule(3);
        layoutParams8.setMargins(0, iF2, 0, iF6);
        layoutParams8.addRule(i26);
        imageGalleryUI.Q.setLayoutParams(layoutParams8);
        RelativeLayout.LayoutParams layoutParams9 = (RelativeLayout.LayoutParams) imageGalleryUI.S.getLayoutParams();
        layoutParams9.removeRule(3);
        layoutParams9.setMargins(0, iF2, 0, iF6);
        layoutParams9.addRule(i26);
        imageGalleryUI.S.setLayoutParams(layoutParams9);
        imageGalleryUI.L7();
        RelativeLayout.LayoutParams layoutParams10 = (RelativeLayout.LayoutParams) imageGalleryUI.M1.getLayoutParams();
        layoutParams10.height = is4.a.h(imageGalleryUI, R.dimen.by);
        layoutParams10.bottomMargin = 0;
        imageGalleryUI.L7();
        imageGalleryUI.M1.setLayoutParams(layoutParams10);
        imageGalleryUI.O7();
        RelativeLayout.LayoutParams layoutParams11 = (RelativeLayout.LayoutParams) imageGalleryUI.f188625c4.getLayoutParams();
        layoutParams11.addRule(3, id6);
        layoutParams11.setMargins(0, iF2, 0, iF6);
        layoutParams11.removeRule(i26);
        imageGalleryUI.O7();
        imageGalleryUI.f188625c4.setLayoutParams(layoutParams11);
        imageGalleryUI.J7();
        RelativeLayout.LayoutParams layoutParams12 = (RelativeLayout.LayoutParams) imageGalleryUI.Y.getLayoutParams();
        layoutParams12.removeRule(3);
        layoutParams12.setMargins(0, iF2, iF3, iF6);
        layoutParams12.addRule(i26);
        imageGalleryUI.J7();
        imageGalleryUI.Y.setLayoutParams(layoutParams12);
        imageGalleryUI.F7();
        RelativeLayout.LayoutParams layoutParams13 = (RelativeLayout.LayoutParams) imageGalleryUI.f188702x0.f189340a.getLayoutParams();
        layoutParams13.removeRule(3);
        layoutParams13.setMargins(0, iF2, iF3, iF6);
        layoutParams13.addRule(i26);
        imageGalleryUI.F7();
        imageGalleryUI.f188702x0.f189340a.setLayoutParams(layoutParams13);
        RelativeLayout.LayoutParams layoutParams14 = (RelativeLayout.LayoutParams) imageGalleryUI.f188669p0.getLayoutParams();
        layoutParams14.removeRule(3);
        layoutParams14.setMargins(0, iF2, iF3, iF6);
        layoutParams14.addRule(i26);
        imageGalleryUI.f188669p0.setLayoutParams(layoutParams14);
        RelativeLayout.LayoutParams layoutParams15 = (RelativeLayout.LayoutParams) imageGalleryUI.f188707y0.getLayoutParams();
        layoutParams15.setMargins(iF * 5, 0, 0, i18);
        imageGalleryUI.f188707y0.setLayoutParams(layoutParams15);
        imageGalleryUI.G7();
        RelativeLayout.LayoutParams layoutParams16 = (RelativeLayout.LayoutParams) imageGalleryUI.f188682s1.getLayoutParams();
        layoutParams16.removeRule(3);
        layoutParams16.setMargins(0, iF2, iF3, iF6);
        layoutParams16.addRule(i26);
        imageGalleryUI.G7();
        imageGalleryUI.f188682s1.setLayoutParams(layoutParams16);
        if (imageGalleryUI.f188678r1 == null) {
            imageGalleryUI.f188678r1 = imageGalleryUI.findViewById(R.id.t7h);
        }
        RelativeLayout.LayoutParams layoutParams17 = (RelativeLayout.LayoutParams) imageGalleryUI.f188678r1.getLayoutParams();
        layoutParams17.removeRule(3);
        layoutParams17.setMargins(0, iF2, iF3, iF6);
        layoutParams17.addRule(i26);
        layoutParams17.addRule(20);
        imageGalleryUI.K7();
        imageGalleryUI.f188678r1.setLayoutParams(layoutParams17);
        imageGalleryUI.L7();
        RelativeLayout.LayoutParams layoutParams18 = (RelativeLayout.LayoutParams) imageGalleryUI.J1.getLayoutParams();
        layoutParams18.height = is4.a.f(imageGalleryUI, R.dimen.aki);
        imageGalleryUI.L7();
        imageGalleryUI.J1.setLayoutParams(layoutParams18);
        imageGalleryUI.L7();
        RedesignVideoPlayerSeekBar redesignVideoPlayerSeekBar = imageGalleryUI.D1;
        if (redesignVideoPlayerSeekBar instanceof RedesignVideoPlayerSeekBarWithAnimation) {
            ((RedesignVideoPlayerSeekBarWithAnimation) redesignVideoPlayerSeekBar).setVertical(false);
        }
        imageGalleryUI.L7();
        RelativeLayout.LayoutParams layoutParams19 = (RelativeLayout.LayoutParams) imageGalleryUI.D1.getLayoutParams();
        if (zI) {
            layoutParams19.addRule(2, id6);
            imageGalleryUI.L7();
            imageGalleryUI.D1.setPadding(0, 0, 0, 0);
        } else {
            layoutParams19.addRule(1, R.id.oy5);
            layoutParams19.addRule(0, R.id.ozx);
            layoutParams19.setMargins(0, iF2, 0, iF2);
            layoutParams19.addRule(1, R.id.p1o);
            if (imageGalleryUI.N.getVisibility() == 0) {
                layoutParams19.addRule(1, R.id.p1r);
            }
            if (imageGalleryUI.S.getVisibility() == 0) {
                layoutParams19.addRule(1, R.id.p1q);
            }
        }
        imageGalleryUI.L7();
        imageGalleryUI.D1.setLayoutParams(layoutParams19);
        if (imageGalleryUI.H) {
            imageGalleryUI.H = false;
        }
    }
}
