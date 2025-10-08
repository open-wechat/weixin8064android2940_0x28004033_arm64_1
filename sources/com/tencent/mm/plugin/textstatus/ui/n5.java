package com.tencent.mm.plugin.textstatus.ui;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.RelativeLayout;
import com.tencent.mm.ui.nk;

/* loaded from: classes3.dex */
public final class n5 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f164192d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextStatusDoWhatActivityV2 f164193e;

    public n5(ViewGroup viewGroup, TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2) {
        this.f164192d = viewGroup;
        this.f164193e = textStatusDoWhatActivityV2;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        View view;
        View view2;
        ViewTreeObserver viewTreeObserver;
        ViewGroup viewGroup = this.f164192d;
        if (viewGroup != null && (viewTreeObserver = viewGroup.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnPreDrawListener(this);
        }
        TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2 = this.f164193e;
        com.tencent.mm.plugin.appbrand.service.n4 n4Var = textStatusDoWhatActivityV2.f163624y;
        if (n4Var != null && (view = n4Var.getView()) != null) {
            com.tencent.mm.sdk.platformtools.d2.a(textStatusDoWhatActivityV2);
            is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 50);
            int iK = ((((is4.a.k(com.tencent.mm.sdk.platformtools.a3.f181960a) - nk.h(com.tencent.mm.sdk.platformtools.a3.f181960a)) - textStatusDoWhatActivityV2.V6().getHeight()) - is4.a.a(view.getContext(), 248.0f)) - is4.a.a(view.getContext(), 32.0f)) - nk.c(view.getContext());
            if (iK <= 0) {
                iK = s65.x.a(view.getContext(), 300.0f);
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, iK);
            layoutParams.addRule(9);
            layoutParams.addRule(12);
            view.setLayoutParams(layoutParams);
            com.tencent.mm.plugin.appbrand.service.n4 n4Var2 = textStatusDoWhatActivityV2.f163624y;
            if (n4Var2 != null && (view2 = n4Var2.getView()) != null) {
                view2.requestLayout();
            }
            view.setOutlineProvider(new p64.z1(true, false, is4.a.b(view.getContext(), 12)));
            view.setClipToOutline(true);
            viewGroup.addView(view);
            view.setTranslationY(iK);
        }
        return true;
    }
}
