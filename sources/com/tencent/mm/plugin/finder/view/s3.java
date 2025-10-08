package com.tencent.mm.plugin.finder.view;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.view.TouchableLayout;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class s3 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCollapsibleTextView f124976d;

    public s3(FinderCollapsibleTextView finderCollapsibleTextView) {
        this.f124976d = finderCollapsibleTextView;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        FinderCollapsibleTextView finderCollapsibleTextView = this.f124976d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderCollapsibleTextView$enableContentTextViewClick$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        try {
            o55.r rVar = new o55.r(finderCollapsibleTextView.getContext());
            rVar.f316750x = new o3(finderCollapsibleTextView);
            rVar.L = new p3(finderCollapsibleTextView);
            finderCollapsibleTextView.getContentTextView().setBackgroundResource(R.color.f36142vt);
            FadeNeatTextView contentTextView = finderCollapsibleTextView.getContentTextView();
            q3 q3Var = new q3(finderCollapsibleTextView);
            r3 r3Var = new r3(finderCollapsibleTextView);
            int i16 = TouchableLayout.f200170d;
            rVar.h(contentTextView, q3Var, r3Var, TouchableLayout.f200170d, TouchableLayout.f200171e);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.CollapsibleTextView", "[enableContentTextViewClick] errMsg:" + e16.getMessage(), null);
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/finder/view/FinderCollapsibleTextView$enableContentTextViewClick$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
