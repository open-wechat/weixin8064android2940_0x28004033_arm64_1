package com.tencent.mm.plugin.finder.live.viewmodel;

import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.ui.nk;

/* loaded from: classes.dex */
public final class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n f110785d;

    /* renamed from: e */
    public final /* synthetic */ LinearLayout.LayoutParams f110786e;

    public m(n nVar, LinearLayout.LayoutParams layoutParams) {
        this.f110785d = nVar;
        this.f110786e = layoutParams;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int[] iArr = new int[2];
        n nVar = this.f110785d;
        View view = nVar.f110807f;
        if (view == null) {
            kotlin.jvm.internal.o.o("optionRoot");
            throw null;
        }
        view.getLocationInWindow(iArr);
        int i16 = iArr[1];
        View view2 = nVar.f110807f;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("optionRoot");
            throw null;
        }
        int iC = (nk.b(nVar.getActivity()).y - nk.c(nVar.getActivity())) - (i16 + view2.getHeight());
        LinearLayout linearLayout = nVar.f110806e;
        if (linearLayout == null) {
            kotlin.jvm.internal.o.o("btnContainer");
            throw null;
        }
        int height = iC - linearLayout.getHeight();
        if (height >= 0) {
            LinearLayout.LayoutParams layoutParams = this.f110786e;
            layoutParams.topMargin = height;
            LinearLayout linearLayout2 = nVar.f110806e;
            if (linearLayout2 != null) {
                linearLayout2.setLayoutParams(layoutParams);
            } else {
                kotlin.jvm.internal.o.o("btnContainer");
                throw null;
            }
        }
    }
}
