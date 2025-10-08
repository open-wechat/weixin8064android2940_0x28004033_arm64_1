package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.finder.view.FinderBaseMediaBanner;

/* loaded from: classes2.dex */
public final class ud implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f99003d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderBaseMediaBanner f99004e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f99005f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f99006g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f99007h;

    public ud(c75.s0 s0Var, FinderBaseMediaBanner finderBaseMediaBanner, View view, ViewGroup viewGroup, View view2) {
        this.f99003d = s0Var;
        this.f99004e = finderBaseMediaBanner;
        this.f99005f = view;
        this.f99006g = viewGroup;
        this.f99007h = view2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View childAt;
        ViewGroup viewGroup = this.f99006g;
        int childCount = viewGroup.getChildCount();
        int i16 = 0;
        while (true) {
            if (i16 >= childCount) {
                childAt = this.f99007h;
                break;
            }
            childAt = viewGroup.getChildAt(i16);
            if (childAt.getVisibility() == 0) {
                if (!(childAt.getAlpha() == 0.0f)) {
                    break;
                }
            }
            i16++;
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        int[] iArr3 = new int[2];
        this.f99003d.itemView.getLocationInWindow(iArr);
        FinderBaseMediaBanner finderBaseMediaBanner = this.f99004e;
        finderBaseMediaBanner.getLocationInWindow(iArr2);
        iArr2[0] = iArr2[0] - iArr[0];
        iArr2[1] = iArr2[1] - iArr[1];
        childAt.getLocationInWindow(iArr3);
        iArr3[0] = iArr3[0] - iArr[0];
        iArr3[1] = iArr3[1] - iArr[1];
        View view = this.f99005f;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        int i17 = layoutParams2.topMargin;
        int height = iArr2[1] + finderBaseMediaBanner.getHeight() + view.getHeight();
        int i18 = iArr3[1];
        if (height >= i18) {
            layoutParams2.topMargin = i18 - view.getHeight();
        } else {
            layoutParams2.topMargin = iArr2[1] + finderBaseMediaBanner.getHeight();
        }
        if (layoutParams2.topMargin != i17) {
            view.requestLayout();
        }
    }
}
