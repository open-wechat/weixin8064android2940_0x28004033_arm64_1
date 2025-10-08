package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class j6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ a7 f98065d;

    /* renamed from: e */
    public final /* synthetic */ TextView f98066e;

    /* renamed from: f */
    public final /* synthetic */ c75.s0 f98067f;

    public j6(a7 a7Var, TextView textView, c75.s0 s0Var) {
        this.f98065d = a7Var;
        this.f98066e = textView;
        this.f98067f = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedCommentLevel2Convert$onBindViewHolder$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CommentDrawerContract.NPresenter nPresenter = this.f98065d.f97350e;
        TextView commentFailTV = this.f98066e;
        kotlin.jvm.internal.o.f(commentFailTV, "$commentFailTV");
        nPresenter.u(commentFailTV, this.f98067f.getAdapterPosition());
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentLevel2Convert$onBindViewHolder$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
