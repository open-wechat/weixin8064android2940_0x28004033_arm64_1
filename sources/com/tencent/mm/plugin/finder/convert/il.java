package com.tencent.mm.plugin.finder.convert;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class il implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d */
    public final /* synthetic */ TextView f98019d;

    /* renamed from: e */
    public final /* synthetic */ View f98020e;

    /* renamed from: f */
    public final /* synthetic */ jl f98021f;

    /* renamed from: g */
    public final /* synthetic */ TextView f98022g;

    public il(TextView textView, View view, jl jlVar, TextView textView2) {
        this.f98019d = textView;
        this.f98020e = view;
        this.f98021f = jlVar;
        this.f98022g = textView2;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() throws Resources.NotFoundException {
        int i16;
        TextView textView = this.f98019d;
        textView.getViewTreeObserver().removeOnPreDrawListener(this);
        int[] iArr = new int[2];
        textView.getLocationInWindow(iArr);
        int[] iArr2 = new int[2];
        this.f98022g.getLocationInWindow(iArr2);
        View view = this.f98020e;
        if (view.getVisibility() == 0) {
            int width = view.getWidth();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            int i17 = width + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            i16 = i17 + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
        } else {
            i16 = 0;
        }
        textView.setMaxWidth(((iArr2[0] - iArr[0]) - i16) - view.getResources().getDimensionPixelOffset(R.dimen.dv));
        this.f98021f.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePurchaseListConvert", "adjustNickNameWidth maxWidth:" + textView.getMaxWidth() + ",nicknamePos:" + iArr[0] + '-' + iArr[1] + ", tipsPos:" + iArr2[0] + '-' + iArr2[1] + ",authIconWidth:" + i16, null);
        if (textView.getMaxWidth() <= 0) {
            textView.setMaxWidth(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.db));
        }
        return true;
    }
}
