package com.tencent.mm.plugin.appbrand.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tencent.mm.R;

/* loaded from: classes14.dex */
public final class pb implements c71.k1 {

    /* renamed from: a */
    public final /* synthetic */ AppBrandVideoPreviewUI f84700a;

    /* renamed from: b */
    public final /* synthetic */ View f84701b;

    public pb(AppBrandVideoPreviewUI appBrandVideoPreviewUI, View view) {
        this.f84700a = appBrandVideoPreviewUI;
        this.f84701b = view;
    }

    @Override // c71.k1
    public final void a(boolean z16) {
        View view = this.f84701b;
        AppBrandVideoPreviewUI appBrandVideoPreviewUI = this.f84700a;
        if (z16) {
            ((ImageView) appBrandVideoPreviewUI.findViewById(R.id.l3v)).setVisibility(0);
            ((ImageView) appBrandVideoPreviewUI.findViewById(R.id.l4q)).setVisibility(0);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            ((RelativeLayout.LayoutParams) layoutParams).bottomMargin = appBrandVideoPreviewUI.f84255w;
            return;
        }
        ((ImageView) appBrandVideoPreviewUI.findViewById(R.id.l3v)).setVisibility(8);
        ((ImageView) appBrandVideoPreviewUI.findViewById(R.id.l4q)).setVisibility(8);
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        ((RelativeLayout.LayoutParams) layoutParams2).bottomMargin = appBrandVideoPreviewUI.f84254v;
    }
}
