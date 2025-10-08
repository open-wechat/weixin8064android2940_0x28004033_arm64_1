package com.tencent.mm.plugin.finder.live.viewmodel;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.nk;

/* loaded from: classes.dex */
public final class e4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h4 f110620d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f110621e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f110622f;

    public e4(h4 h4Var, View view, View view2) {
        this.f110620d = h4Var;
        this.f110621e = view;
        this.f110622f = view2;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        View targetView = this.f110621e;
        kotlin.jvm.internal.o.f(targetView, "$targetView");
        this.f110620d.getClass();
        Point pointB = nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
        int i16 = pointB.y;
        int i17 = pointB.x;
        md2.k4 k4Var = md2.k4.f304092a;
        Context context = targetView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        boolean zZ1 = k4Var.Z1(context);
        View view = this.f110622f;
        int dimension = i17 - (zZ1 ? ((int) view.getContext().getResources().getDimension(R.dimen.f36518cz)) * 2 : 0);
        View viewFindViewById = view.findViewById(R.id.qru);
        View viewFindViewById2 = view.findViewById(R.id.qrx);
        int[] iArrS = ah0.v.s(targetView);
        int width = iArrS[0] + targetView.getWidth();
        int i18 = i16 - iArrS[1];
        if (i18 < 0) {
            i18 = 0;
        }
        targetView.getContext().getResources().getDimension(R.dimen.f36459bj);
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i18);
        ViewGroup.LayoutParams layoutParams = viewFindViewById2.getLayoutParams();
        LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            ViewGroup.LayoutParams layoutParams3 = viewFindViewById2.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
            int i19 = marginLayoutParams != null ? marginLayoutParams.leftMargin : 0;
            ViewGroup.LayoutParams layoutParams4 = viewFindViewById2.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
            int i26 = marginLayoutParams2 != null ? marginLayoutParams2.topMargin : 0;
            int i27 = dimension - width;
            if (i27 < 0) {
                i27 = 0;
            }
            ViewGroup.LayoutParams layoutParams5 = viewFindViewById2.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams5 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams5 : null;
            layoutParams2.setMargins(i19, i26, i27, marginLayoutParams3 != null ? marginLayoutParams3.bottomMargin : 0);
        }
        float width2 = (dimension - width) + (((targetView.getWidth() / 6) / 2) - (view.getContext().getResources().getDimension(R.dimen.f36491ca) / 2));
        ViewGroup.LayoutParams layoutParams6 = viewFindViewById.getLayoutParams();
        LinearLayout.LayoutParams layoutParams7 = layoutParams6 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams6 : null;
        if (layoutParams7 != null) {
            layoutParams7.rightMargin = (int) width2;
            viewFindViewById.setLayoutParams(layoutParams7);
        }
    }
}
