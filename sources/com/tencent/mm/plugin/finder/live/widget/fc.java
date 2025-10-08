package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class fc implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ic f111793d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f111794e;

    public fc(ic icVar, View view) {
        this.f111793d = icVar;
        this.f111794e = view;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        int iB;
        int width;
        ic icVar = this.f111793d;
        icVar.f112072b.getViewTreeObserver().removeOnPreDrawListener(this);
        cc ccVar = icVar.f112071a.f111332j;
        icVar.getClass();
        int i16 = com.tencent.mm.ui.nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).x;
        View view = this.f111794e;
        int[] iArrS = ah0.v.s(view);
        int i17 = iArrS[0];
        int height = iArrS[1];
        cc ccVar2 = cc.f111427d;
        bc bcVar = icVar.f112071a;
        if (ccVar == ccVar2) {
            iB = view.getHeight();
        } else {
            height -= icVar.f112072b.getHeight();
            iB = is4.a.b(bcVar.f111323a, 8);
        }
        int i18 = height + iB;
        int width2 = i17 + (view.getWidth() / 2);
        int iB2 = is4.a.b(bcVar.f111323a, 16);
        TextView textView = icVar.f112076f;
        if (width2 - (textView.getWidth() / 2) < iB2) {
            width = iB2;
        } else {
            int i19 = i16 - iB2;
            width = (textView.getWidth() / 2) + width2 > i19 ? i19 - textView.getWidth() : width2 - (textView.getWidth() / 2);
        }
        PopupWindow popupWindow = icVar.f112073c;
        popupWindow.dismiss();
        popupWindow.showAtLocation(view, 51, width, i18);
        popupWindow.setOnDismissListener(new dc(icVar));
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            if (width < iB2) {
                width = iB2;
            }
            marginLayoutParams.leftMargin = width;
            marginLayoutParams.rightMargin = iB2;
        }
        ImageView arrowTopView = icVar.f112074d;
        kotlin.jvm.internal.o.f(arrowTopView, "arrowTopView");
        icVar.a(arrowTopView, width2);
        ImageView arrowBottomView = icVar.f112075e;
        kotlin.jvm.internal.o.f(arrowBottomView, "arrowBottomView");
        icVar.a(arrowBottomView, width2);
        View view2 = icVar.f112072b;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveCommonGuideWidget", "adjustWidget", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/live/widget/FinderLiveCommonGuideWidget$Orientation;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/widget/FinderLiveCommonGuideWidget", "adjustWidget", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/live/widget/FinderLiveCommonGuideWidget$Orientation;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        bcVar.f111325c.invoke();
        return true;
    }
}
