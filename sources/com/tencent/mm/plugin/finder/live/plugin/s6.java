package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveTextIndicator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class s6 extends androidx.recyclerview.widget.t2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q7 f108222d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f108223e;

    public s6(q7 q7Var, ViewGroup viewGroup) {
        this.f108222d = q7Var;
        this.f108223e = viewGroup;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) throws JSONException, Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLinkListPlugin$3", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        if (i16 == 0) {
            q7 q7Var = this.f108222d;
            Iterator it = q7Var.N.iterator();
            while (it.hasNext()) {
                ((com.tencent.mm.plugin.finder.live.view.j2) it.next()).a(q7Var.Q);
            }
            int i17 = q7Var.Q;
            FinderLiveTextIndicator finderLiveTextIndicator = q7Var.f107935s;
            if (i17 == 0) {
                List list = ((zd2.d4) q7Var.P0(zd2.d4.class)).f443702q;
                kotlin.jvm.internal.o.f(list, "<get-newLinkMicUserList>(...)");
                ph5.h0.A(list, q6.f107929d);
                finderLiveTextIndicator.a(((zd2.d4) q7Var.P0(zd2.d4.class)).f4() > 0);
                ((yc2.h0) bv4.n0.c(yc2.h0.class)).rd(yc2.m2.f434108n, "", -1, -1);
                q7Var.f107936t.setBackgroundDrawable(this.f108223e.getContext().getResources().getDrawable(R.drawable.aja));
            } else if (i17 == 1) {
                List list2 = ((zd2.d4) q7Var.P0(zd2.d4.class)).f443702q;
                kotlin.jvm.internal.o.f(list2, "<get-newLinkMicUserList>(...)");
                ph5.h0.A(list2, r6.f108062d);
                finderLiveTextIndicator.b(((zd2.d4) q7Var.P0(zd2.d4.class)).g4() > 0);
                ((yc2.h0) bv4.n0.c(yc2.h0.class)).rd(yc2.m2.f434109o, "", -1, -1);
            }
            int i18 = q7Var.Q;
            TextView textView = finderLiveTextIndicator.f109743e;
            TextView textView2 = finderLiveTextIndicator.f109742d;
            if (i18 == 0) {
                textView2.setAlpha(1.0f);
                textView.setAlpha(0.5f);
            } else {
                textView2.setAlpha(0.5f);
                textView.setAlpha(1.0f);
            }
            q7Var.u1();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLinkListPlugin$3", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        int measuredWidth;
        int measuredWidth2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLinkListPlugin$3", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        FinderLiveTextIndicator finderLiveTextIndicator = this.f108222d.f107935s;
        int i18 = com.tencent.mm.ui.nk.b(this.f108223e.getContext()).x;
        finderLiveTextIndicator.getClass();
        float f16 = i18;
        float fAbs = (Math.abs(i16) / f16) * 0.3f;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveTextIndicator", "runTabColorAnimation dx: " + i16 + " totalX: " + i18 + " alphaOffset: " + fAbs + " offest: " + (Math.abs(i16) / f16), null);
        TextView textView = finderLiveTextIndicator.f109742d;
        TextView textView2 = finderLiveTextIndicator.f109743e;
        if (i16 > 0) {
            float alpha = textView.getAlpha() - fAbs;
            textView.setAlpha(alpha >= 0.5f ? alpha : 0.5f);
            float alpha2 = textView2.getAlpha() + fAbs;
            textView2.setAlpha(alpha2 <= 1.0f ? alpha2 : 1.0f);
        } else {
            float alpha3 = textView.getAlpha() + fAbs;
            textView.setAlpha(alpha3 <= 1.0f ? alpha3 : 1.0f);
            float alpha4 = textView2.getAlpha() - fAbs;
            textView2.setAlpha(alpha4 >= 0.5f ? alpha4 : 0.5f);
        }
        ViewGroup.LayoutParams layoutParams = finderLiveTextIndicator.f109747i.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        float marginStart = ((ViewGroup.MarginLayoutParams) layoutParams).getMarginStart() + textView.getMeasuredWidth() + finderLiveTextIndicator.f109744f.getMeasuredWidth();
        float fAbs2 = (Math.abs(i16) / f16) * marginStart;
        View view = finderLiveTextIndicator.f109748m;
        if (i16 > 0) {
            float translationX = view.getTranslationX() + fAbs2;
            if (translationX <= marginStart) {
                marginStart = translationX;
            }
            view.setTranslationX(marginStart);
        } else {
            float translationX2 = view.getTranslationX() - fAbs2;
            if (translationX2 < 0.0f) {
                translationX2 = 0.0f;
            }
            view.setTranslationX(translationX2);
        }
        int iAbs = Math.abs(textView.getMeasuredWidth() - textView2.getMeasuredWidth());
        if (iAbs == 0) {
            view.getLayoutParams().width = textView.getMeasuredWidth();
        } else {
            if (textView.getMeasuredWidth() > textView2.getMeasuredWidth()) {
                measuredWidth = textView.getMeasuredWidth();
                measuredWidth2 = textView2.getMeasuredWidth();
            } else {
                measuredWidth = textView2.getMeasuredWidth();
                measuredWidth2 = textView.getMeasuredWidth();
            }
            float fAbs3 = (Math.abs(i16) / f16) * iAbs;
            if (textView.getMeasuredWidth() > textView2.getMeasuredWidth()) {
                if (i16 > 0) {
                    ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                    int i19 = view.getLayoutParams().width - ((int) fAbs3);
                    if (i19 >= measuredWidth2) {
                        measuredWidth2 = i19;
                    }
                    layoutParams2.width = measuredWidth2;
                } else {
                    ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                    int i26 = view.getLayoutParams().width + ((int) fAbs3);
                    if (i26 <= measuredWidth) {
                        measuredWidth = i26;
                    }
                    layoutParams3.width = measuredWidth;
                }
            } else if (i16 > 0) {
                ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
                int i27 = view.getLayoutParams().width + ((int) fAbs3);
                if (i27 <= measuredWidth) {
                    measuredWidth = i27;
                }
                layoutParams4.width = measuredWidth;
            } else {
                ViewGroup.LayoutParams layoutParams5 = view.getLayoutParams();
                int i28 = view.getLayoutParams().width - ((int) fAbs3);
                if (i28 >= measuredWidth2) {
                    measuredWidth2 = i28;
                }
                layoutParams5.width = measuredWidth2;
            }
        }
        view.requestLayout();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLinkListPlugin$3", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
