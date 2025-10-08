package com.tencent.mm.plugin.setting.ui.setting;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;

/* loaded from: classes6.dex */
public class w3 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d */
    public final /* synthetic */ SelfQRCodeUI f152145d;

    public w3(SelfQRCodeUI selfQRCodeUI) {
        this.f152145d = selfQRCodeUI;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        SelfQRCodeUI selfQRCodeUI = this.f152145d;
        selfQRCodeUI.f150812q.getViewTreeObserver().removeOnPreDrawListener(this);
        int iA = com.tencent.mm.ui.lk.a(selfQRCodeUI.getContext(), 500);
        if (selfQRCodeUI.f150812q.getWidth() > iA) {
            ViewGroup.LayoutParams layoutParams = selfQRCodeUI.f150812q.getLayoutParams();
            layoutParams.width = iA;
            selfQRCodeUI.f150812q.setLayoutParams(layoutParams);
        }
        LinearLayout linearLayout = selfQRCodeUI.f150813r;
        if (linearLayout == null || linearLayout.getWidth() <= iA) {
            return true;
        }
        ViewGroup.LayoutParams layoutParams2 = selfQRCodeUI.f150813r.getLayoutParams();
        layoutParams2.width = iA;
        selfQRCodeUI.f150813r.setLayoutParams(layoutParams2);
        return true;
    }
}
