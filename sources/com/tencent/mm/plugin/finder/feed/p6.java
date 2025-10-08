package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import wq4.h47;

/* loaded from: classes2.dex */
public final class p6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f102855d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f102856e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b7 f102857f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.view.w2 f102858g;

    public p6(TextView textView, String str, b7 b7Var, com.tencent.mm.plugin.finder.view.w2 w2Var) {
        this.f102855d = textView;
        this.f102856e = str;
        this.f102857f = b7Var;
        this.f102858g = w2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/FinderCommentDrawerPresenter$showSortBottomSheet$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TextView textView = this.f102855d;
        if (textView != null) {
            textView.setText(this.f102856e);
        }
        b7.i(this.f102857f, h47.emFinderGetCommentListSortType_Latest);
        this.f102858g.h();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/FinderCommentDrawerPresenter$showSortBottomSheet$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
