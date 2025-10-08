package com.tencent.mm.plugin.finder.profile;

import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.ui.search.FTSEditTextView;
import com.tencent.mm.ui.search.FTSSearchView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class a0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f116388d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b0 f116389e;

    public a0(LinearLayout linearLayout, b0 b0Var) {
        this.f116388d = linearLayout;
        this.f116389e = b0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        FTSEditTextView ftsEditText;
        FTSEditTextView ftsEditText2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/FinderProfilePoiListView$initSearch$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f116388d.setVisibility(8);
        b0 b0Var = this.f116389e;
        FTSSearchView fTSSearchView = b0Var.f116400p;
        if (fTSSearchView != null) {
            fTSSearchView.setVisibility(0);
        }
        FTSSearchView fTSSearchView2 = b0Var.f116400p;
        if (fTSSearchView2 != null && (ftsEditText2 = fTSSearchView2.getFtsEditText()) != null) {
            ftsEditText2.m();
        }
        FTSSearchView fTSSearchView3 = b0Var.f116400p;
        if (fTSSearchView3 != null && (ftsEditText = fTSSearchView3.getFtsEditText()) != null) {
            ftsEditText.s();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/FinderProfilePoiListView$initSearch$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
