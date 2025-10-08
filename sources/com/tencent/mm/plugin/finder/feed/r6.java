package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import wq4.h47;

/* loaded from: classes2.dex */
public final class r6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f103049d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f103050e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b7 f103051f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.view.w2 f103052g;

    public r6(TextView textView, String str, b7 b7Var, com.tencent.mm.plugin.finder.view.w2 w2Var) {
        this.f103049d = textView;
        this.f103050e = str;
        this.f103051f = b7Var;
        this.f103052g = w2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/FinderCommentDrawerPresenter$showSortBottomSheet$1$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TextView textView = this.f103049d;
        if (textView != null) {
            textView.setText(this.f103050e);
        }
        b7.i(this.f103051f, h47.emFinderGetCommentListSortType_MostInteractions);
        this.f103052g.h();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/FinderCommentDrawerPresenter$showSortBottomSheet$1$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
