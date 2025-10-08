package com.tencent.mm.plugin.luckymoney.ui;

import android.content.res.Resources;
import android.view.ViewGroup;
import android.widget.LinearLayout;

/* loaded from: classes3.dex */
public final class u3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a4 f138863d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f138864e;

    public u3(a4 a4Var, LinearLayout linearLayout) {
        this.f138863d = a4Var;
        this.f138864e = linearLayout;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        a4 a4Var = this.f138863d;
        int iH = com.tencent.mm.ui.nk.h(a4Var.getActivity());
        int iA = com.tencent.mm.ui.nk.a(a4Var.getActivity());
        LinearLayout linearLayout = this.f138864e;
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
