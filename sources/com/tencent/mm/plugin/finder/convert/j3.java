package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class j3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f4 f98061d;

    /* renamed from: e */
    public final /* synthetic */ TextView f98062e;

    /* renamed from: f */
    public final /* synthetic */ c75.s0 f98063f;

    public j3(f4 f4Var, TextView textView, c75.s0 s0Var) {
        this.f98061d = f4Var;
        this.f98062e = textView;
        this.f98063f = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedCommentConvert$onBindViewHolder$26", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CommentDrawerContract.NPresenter nPresenter = this.f98061d.f97744e;
        TextView commentFailTV = this.f98062e;
        kotlin.jvm.internal.o.f(commentFailTV, "$commentFailTV");
        nPresenter.u(commentFailTV, this.f98063f.getAdapterPosition());
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentConvert$onBindViewHolder$26", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
