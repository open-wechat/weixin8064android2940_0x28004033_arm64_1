package com.tencent.mm.plugin.finder.live.wish.view;

import android.content.res.Resources;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.k0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import com.tencent.mm.view.recyclerview.MaxHeightWxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import qb2.nc;

/* loaded from: classes.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f113843d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RoundedCornerFrameLayout f113844e;

    public b(w wVar, RoundedCornerFrameLayout roundedCornerFrameLayout) {
        this.f113843d = wVar;
        this.f113844e = roundedCornerFrameLayout;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        LinearLayout.LayoutParams layoutParams;
        RoundedCornerFrameLayout avatarViewBg = this.f113844e;
        kotlin.jvm.internal.o.f(avatarViewBg, "$avatarViewBg");
        w wVar = this.f113843d;
        View view = wVar.f113895l;
        kotlin.jvm.internal.o.d(view);
        Point pointB = nk.b(a3.f181960a);
        int i16 = pointB.y;
        int i17 = pointB.x;
        View viewFindViewById = view.findViewById(R.id.f3u);
        int[] iArrS = ah0.v.s(avatarViewBg);
        int i18 = iArrS[0];
        int width = avatarViewBg.getWidth() + i18;
        int i19 = iArrS[1];
        float dimension = avatarViewBg.getContext().getResources().getDimension(R.dimen.f36459bj);
        k0 k0Var = nc.f334687d;
        if (k0Var != null ? k0Var.isLandscape() : false) {
            view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), (int) ((i16 - i19) - dimension));
            TextView textView = (TextView) view.findViewById(R.id.f3w);
            float width2 = (i17 - width) + ((avatarViewBg.getWidth() / 2) - (view.getContext().getResources().getDimension(R.dimen.f36506cn) / 2));
            ViewGroup.LayoutParams layoutParams2 = viewFindViewById.getLayoutParams();
            LinearLayout.LayoutParams layoutParams3 = layoutParams2 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams2 : null;
            if (layoutParams3 != null) {
                layoutParams3.rightMargin = (int) width2;
                viewFindViewById.setLayoutParams(layoutParams3);
            }
            int iMeasureText = ((int) textView.getPaint().measureText(textView.getText().toString())) + textView.getPaddingLeft() + textView.getPaddingRight();
            MaxHeightWxRecyclerView maxHeightWxRecyclerView = wVar.f113884a;
            int width3 = ((maxHeightWxRecyclerView != null ? maxHeightWxRecyclerView.getWidth() : 0) / 2) - (iMeasureText / 2);
            if (width3 < 0) {
                width3 = 0;
            }
            ViewGroup.LayoutParams layoutParams4 = textView.getLayoutParams();
            layoutParams = layoutParams4 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams4 : null;
            if (layoutParams != null) {
                layoutParams.rightMargin = width3;
                textView.setLayoutParams(layoutParams);
            }
        } else {
            view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), (int) ((i16 - i19) - dimension));
            float width4 = i18 + ((avatarViewBg.getWidth() / 2) - (view.getContext().getResources().getDimension(R.dimen.f36506cn) / 2));
            ViewGroup.LayoutParams layoutParams5 = viewFindViewById.getLayoutParams();
            layoutParams = layoutParams5 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams5 : null;
            if (layoutParams != null) {
                layoutParams.leftMargin = (int) width4;
                viewFindViewById.setLayoutParams(layoutParams);
            }
        }
        View view2 = wVar.f113895l;
        kotlin.jvm.internal.o.d(view2);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/wish/view/GiftWallViewHelper$GiftWallItemConvert$onBindViewHolder$3$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/wish/view/GiftWallViewHelper$GiftWallItemConvert$onBindViewHolder$3$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
