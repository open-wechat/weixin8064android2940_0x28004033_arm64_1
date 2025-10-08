package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class k3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f4 f98165d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f98166e;

    /* renamed from: f */
    public final /* synthetic */ sf2.y0 f98167f;

    public k3(f4 f4Var, c75.s0 s0Var, sf2.y0 y0Var) {
        this.f98165d = f4Var;
        this.f98166e = s0Var;
        this.f98167f = y0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedCommentConvert$onBindViewHolder$27$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CommentDrawerContract.NPresenter nPresenter = this.f98165d.f97744e;
        View itemView = this.f98166e.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        nPresenter.g0(itemView, this.f98167f);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentConvert$onBindViewHolder$27$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
