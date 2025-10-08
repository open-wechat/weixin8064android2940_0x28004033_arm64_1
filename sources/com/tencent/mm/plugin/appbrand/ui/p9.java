package com.tencent.mm.plugin.appbrand.ui;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.ui.wj;

/* loaded from: classes8.dex */
public final class p9 {

    /* renamed from: a, reason: collision with root package name */
    public final View f84695a;

    /* renamed from: b, reason: collision with root package name */
    public final oh5.g f84696b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f84697c;

    /* renamed from: d, reason: collision with root package name */
    public String f84698d;

    public p9(View.OnClickListener onClickListener, View root) {
        kotlin.jvm.internal.o.g(root, "root");
        this.f84695a = root;
        oh5.i iVar = oh5.i.f319905f;
        this.f84696b = oh5.h.b(iVar, new n9(this));
        oh5.g gVarB = oh5.h.b(iVar, new o9(this));
        this.f84697c = oh5.h.b(iVar, new m9(this));
        Button button = (Button) gVarB.getValue();
        if (button != null) {
            button.setOnClickListener(onClickListener);
        }
    }

    public final void a(nb1.m orientation) {
        kotlin.jvm.internal.o.g(orientation, "orientation");
        int iOrdinal = orientation.ordinal();
        oh5.g gVar = this.f84696b;
        View view = this.f84695a;
        if (iOrdinal == 0 || iOrdinal == 1) {
            ImageView imageView = (ImageView) gVar.getValue();
            if (imageView != null) {
                wj.e(imageView, view.getContext().getResources().getDimensionPixelSize(R.dimen.f36922ai1));
            }
            wj.f(view, view.getContext().getResources().getDimensionPixelSize(R.dimen.ahz));
        } else {
            ImageView imageView2 = (ImageView) gVar.getValue();
            if (imageView2 != null) {
                wj.e(imageView2, view.getContext().getResources().getDimensionPixelSize(R.dimen.f36923ai2));
            }
            wj.f(view, view.getContext().getResources().getDimensionPixelSize(R.dimen.f36921ai0));
        }
        view.requestLayout();
    }
}
