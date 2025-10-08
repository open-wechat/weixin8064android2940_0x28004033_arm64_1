package com.tencent.mm.plugin.luckymoney.ui;

import android.content.res.Resources;
import android.view.ViewGroup;
import android.widget.LinearLayout;

/* loaded from: classes3.dex */
public final class p9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v9 f138674d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f138675e;

    public p9(v9 v9Var, LinearLayout linearLayout) {
        this.f138674d = v9Var;
        this.f138675e = linearLayout;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        v9 v9Var = this.f138674d;
        int iH = com.tencent.mm.ui.nk.h(v9Var.getActivity());
        int iA = com.tencent.mm.ui.nk.a(v9Var.getActivity());
        LinearLayout linearLayout = this.f138675e;
        int height = iH + ((iA - linearLayout.getHeight()) / 2);
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = height;
        }
        linearLayout.setLayoutParams(marginLayoutParams);
        if (linearLayout.getHeight() != 0) {
            float height2 = linearLayout.getHeight() / 2;
            if (linearLayout != null) {
                linearLayout.setOutlineProvider(new t55.a(true, true, height2));
            }
            if (linearLayout == null) {
                return;
            }
            linearLayout.setClipToOutline(true);
            return;
        }
        float fB = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 14);
        if (linearLayout != null) {
            linearLayout.setOutlineProvider(new t55.a(true, true, fB));
        }
        if (linearLayout == null) {
            return;
        }
        linearLayout.setClipToOutline(true);
    }
}
