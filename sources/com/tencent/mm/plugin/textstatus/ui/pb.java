package com.tencent.mm.plugin.textstatus.ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class pb extends com.tencent.mm.plugin.sns.ui.x6 {
    public boolean C;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pb(Context context, p04.o resCollector) {
        super(context, resCollector);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(resCollector, "resCollector");
    }

    @Override // com.tencent.mm.plugin.sns.ui.xi, android.widget.ExpandableListAdapter
    public int getGroupCount() {
        p04.o oVar = this.f161654f;
        oVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getHeaderGroupCount", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleResCollector");
        int size = oVar.l().size();
        SnsMethodCalculate.markEndTimeMs("getHeaderGroupCount", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleResCollector");
        return size;
    }

    @Override // com.tencent.mm.plugin.sns.ui.xi, android.widget.ExpandableListAdapter
    public View getGroupView(int i16, boolean z16, View view, ViewGroup viewGroup) {
        View groupView = super.getGroupView(i16, z16, view, viewGroup);
        Object tag = groupView.getTag();
        com.tencent.mm.plugin.sns.ui.widget.n nVar = tag instanceof com.tencent.mm.plugin.sns.ui.widget.n ? (com.tencent.mm.plugin.sns.ui.widget.n) tag : null;
        p04.o oVar = this.f161654f;
        int iN = oVar.n(i16);
        if (iN == 5 && this.C) {
            View view2 = new View(this.f161656h);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusLabelAdapter", "getGroupView", "(IZLandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/textstatus/ui/TextStatusLabelAdapter", "getGroupView", "(IZLandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return view2;
        }
        TextView textView = nVar != null ? nVar.f161357a : null;
        int iJ = oVar.j(iN);
        int iM = oVar.m(iN);
        int iK = oVar.k(iN);
        ViewGroup.LayoutParams layoutParams = textView != null ? textView.getLayoutParams() : null;
        RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
        ImageView imageView = nVar != null ? nVar.f161361e : null;
        if (imageView != null) {
            imageView.setVisibility(iJ);
        }
        TextView textView2 = nVar != null ? nVar.f161358b : null;
        if (textView2 != null) {
            textView2.setVisibility(iM);
        }
        groupView.setPadding(iK, groupView.getPaddingTop(), groupView.getPaddingRight(), groupView.getPaddingBottom());
        if (iM == 8) {
            if (layoutParams2 != null) {
                layoutParams2.addRule(15, -1);
            }
            if (layoutParams2 != null) {
                layoutParams2.removeRule(10);
            }
        } else {
            if (layoutParams2 != null) {
                layoutParams2.addRule(10, -1);
            }
            if (layoutParams2 != null) {
                layoutParams2.removeRule(15);
            }
        }
        if (textView != null) {
            textView.setLayoutParams(layoutParams2);
            textView.setSingleLine();
            textView.setMaxLines(1);
            textView.setEllipsize(TextUtils.TruncateAt.END);
        }
        return groupView;
    }
}
