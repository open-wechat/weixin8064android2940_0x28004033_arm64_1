package com.tencent.mm.plugin.finder.live.widget;

import android.content.res.Resources;
import android.text.style.UpdateLayout;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.Collection;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class pm implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zm f112834d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f112835e;

    public pm(zm zmVar, LinkedList linkedList) {
        this.f112834d = zmVar;
        this.f112835e = linkedList;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        int iZ0;
        zm zmVar = this.f112834d;
        View view = zmVar.N1;
        ViewGroup viewGroup = view != null ? (ViewGroup) view.findViewById(R.id.f__) : null;
        View view2 = zmVar.N1;
        ViewGroup viewGroup2 = view2 != null ? (ViewGroup) view2.findViewById(R.id.f_6) : null;
        ViewGroup viewGroup3 = zmVar.f113815w1;
        TextView textView = zmVar.f113810r1;
        if (viewGroup == null || viewGroup2 == null || viewGroup3 == null || textView == null) {
            iZ0 = 0;
        } else {
            iZ0 = md2.k4.f304092a.Z0(viewGroup, new int[]{viewGroup2.getId()});
            int id6 = textView.getId();
            int childCount = viewGroup3.getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt = viewGroup3.getChildAt(i16);
                kotlin.jvm.internal.o.f(childAt, "getChildAt(...)");
                if (childAt.getId() != id6 && childAt.getVisibility() == 0) {
                    int width = childAt.getWidth();
                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                    int i17 = width + (marginLayoutParams != null ? marginLayoutParams.leftMargin : 0);
                    ViewGroup.LayoutParams layoutParams2 = childAt.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                    iZ0 -= i17 + (marginLayoutParams2 != null ? marginLayoutParams2.rightMargin : 0);
                }
            }
            TextView textView2 = zmVar.f113810r1;
            if (textView2 != null) {
                textView2.setWidth(iZ0);
            }
        }
        oh5.l lVarC = ud2.c1.c(ud2.c1.f372194a, zmVar.f113810r1, zmVar.f111497e, " ", this.f112835e, new int[]{2, 13, 14, 17, 15, 16}, ud2.g2.f372234i, null, 4, Integer.valueOf(iZ0), null, 576, null);
        Object obj = lVarC.f319908e;
        if (!(!((Collection) obj).isEmpty())) {
            TextView textView3 = zmVar.f113810r1;
            if (textView3 != null) {
                textView3.setText("");
            }
            TextView textView4 = zmVar.f113810r1;
            if (textView4 == null) {
                return;
            }
            textView4.setVisibility(8);
            return;
        }
        TextView textView5 = zmVar.f113810r1;
        if (textView5 != null) {
            textView5.setText((CharSequence) lVarC.f319907d);
        }
        TextView textView6 = zmVar.f113810r1;
        if (textView6 != null) {
            textView6.setVisibility(0);
        }
        TextView textView7 = zmVar.f113810r1;
        if (textView7 == null) {
            return;
        }
        int iA = 0;
        for (UpdateLayout updateLayout : (Iterable) obj) {
            ud2.c2 c2Var = updateLayout instanceof ud2.c2 ? (ud2.c2) updateLayout : null;
            iA += c2Var != null ? c2Var.a() : 0;
        }
        textView7.setWidth(iA);
    }
}
