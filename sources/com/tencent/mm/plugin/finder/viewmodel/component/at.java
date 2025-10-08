package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.FinderNpsSurveyView;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import wq4.wc2;

/* loaded from: classes.dex */
public final class at implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ c75.s0 f125779d;

    /* renamed from: e */
    public final /* synthetic */ FinderNpsSurveyView f125780e;

    /* renamed from: f */
    public final /* synthetic */ bu f125781f;

    public at(c75.s0 s0Var, FinderNpsSurveyView finderNpsSurveyView, bu buVar) {
        this.f125779d = s0Var;
        this.f125780e = finderNpsSurveyView;
        this.f125781f = buVar;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        c75.s0 itemHolder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(itemHolder, "itemHolder");
        com.tencent.mm.plugin.finder.feed.model.m5 m5Var = (com.tencent.mm.plugin.finder.feed.model.m5) itemHolder.f20435i;
        wc2 wc2Var = m5Var.f102304d;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", "onItemClick wording = " + m5Var.getString(1) + " answerId = " + m5Var.getLong(0), null);
        TextView textView = (TextView) itemHolder.n(R.id.nsm);
        if (textView != null) {
            c75.s0 s0Var = this.f125779d;
            FinderNpsSurveyView finderNpsSurveyView = this.f125780e;
            bu buVar = this.f125781f;
            textView.setTextColor(s0Var.f20431e.getResources().getColor(R.color.BW_0_Alpha_0_9));
            textView.setBackgroundResource(R.drawable.yi);
            WxRecyclerView wxRecyclerView = finderNpsSurveyView.f100297d;
            if (wxRecyclerView != null) {
                int childCount = wxRecyclerView.getChildCount();
                for (int i17 = 0; i17 < childCount; i17++) {
                    wxRecyclerView.getChildAt(i17).setEnabled(false);
                }
            }
            rd5.u0 u0Var = rd5.t0.f344539d;
            zs zsVar = new zs(buVar, s0Var, wc2Var, m5Var);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(zsVar, 500L, false);
        }
    }
}
