package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class y3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f122263d;

    /* renamed from: e */
    public final /* synthetic */ FinderCreateContactUI f122264e;

    /* renamed from: f */
    public final /* synthetic */ int f122265f;

    public y3(boolean z16, FinderCreateContactUI finderCreateContactUI, int i16) {
        this.f122263d = z16;
        this.f122264e = finderCreateContactUI;
        this.f122265f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16 = this.f122263d;
        FinderCreateContactUI finderCreateContactUI = this.f122264e;
        if (z16) {
            View view = finderCreateContactUI.f120849q;
            if (view == null) {
                kotlin.jvm.internal.o.o("scrollContainer");
                throw null;
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(view.getLayoutParams());
            layoutParams.height = finderCreateContactUI.U - this.f122265f;
            View view2 = finderCreateContactUI.f120849q;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("scrollContainer");
                throw null;
            }
            view2.setLayoutParams(layoutParams);
            View view3 = finderCreateContactUI.E;
            if (view3 == null) {
                kotlin.jvm.internal.o.o("editTopSpace");
                throw null;
            }
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(view3.getLayoutParams());
            layoutParams2.height = is4.a.h(finderCreateContactUI, R.dimen.cn);
            View view4 = finderCreateContactUI.E;
            if (view4 == null) {
                kotlin.jvm.internal.o.o("editTopSpace");
                throw null;
            }
            view4.setLayoutParams(layoutParams2);
            View view5 = finderCreateContactUI.F;
            if (view5 == null) {
                kotlin.jvm.internal.o.o("editMiddleSpace");
                throw null;
            }
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(view5.getLayoutParams());
            layoutParams3.height = is4.a.h(finderCreateContactUI, R.dimen.dr);
            View view6 = finderCreateContactUI.F;
            if (view6 == null) {
                kotlin.jvm.internal.o.o("editMiddleSpace");
                throw null;
            }
            view6.setLayoutParams(layoutParams3);
            View view7 = finderCreateContactUI.G;
            if (view7 == null) {
                kotlin.jvm.internal.o.o("editBottomSpace");
                throw null;
            }
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(view7.getLayoutParams());
            layoutParams4.height = is4.a.h(finderCreateContactUI, R.dimen.cn);
            View view8 = finderCreateContactUI.G;
            if (view8 != null) {
                view8.setLayoutParams(layoutParams4);
                return;
            } else {
                kotlin.jvm.internal.o.o("editBottomSpace");
                throw null;
            }
        }
        View view9 = finderCreateContactUI.f120849q;
        if (view9 == null) {
            kotlin.jvm.internal.o.o("scrollContainer");
            throw null;
        }
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(view9.getLayoutParams());
        layoutParams5.height = -1;
        View view10 = finderCreateContactUI.f120849q;
        if (view10 == null) {
            kotlin.jvm.internal.o.o("scrollContainer");
            throw null;
        }
        view10.setLayoutParams(layoutParams5);
        View view11 = finderCreateContactUI.E;
        if (view11 == null) {
            kotlin.jvm.internal.o.o("editTopSpace");
            throw null;
        }
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(view11.getLayoutParams());
        layoutParams6.height = is4.a.h(finderCreateContactUI, R.dimen.dn);
        View view12 = finderCreateContactUI.E;
        if (view12 == null) {
            kotlin.jvm.internal.o.o("editTopSpace");
            throw null;
        }
        view12.setLayoutParams(layoutParams6);
        View view13 = finderCreateContactUI.F;
        if (view13 == null) {
            kotlin.jvm.internal.o.o("editMiddleSpace");
            throw null;
        }
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(view13.getLayoutParams());
        layoutParams7.height = -2;
        layoutParams7.weight = 1.0f;
        View view14 = finderCreateContactUI.F;
        if (view14 == null) {
            kotlin.jvm.internal.o.o("editMiddleSpace");
            throw null;
        }
        view14.setLayoutParams(layoutParams7);
        View view15 = finderCreateContactUI.G;
        if (view15 == null) {
            kotlin.jvm.internal.o.o("editBottomSpace");
            throw null;
        }
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(view15.getLayoutParams());
        layoutParams8.height = is4.a.h(finderCreateContactUI, R.dimen.bu);
        View view16 = finderCreateContactUI.G;
        if (view16 != null) {
            view16.setLayoutParams(layoutParams8);
        } else {
            kotlin.jvm.internal.o.o("editBottomSpace");
            throw null;
        }
    }
}
