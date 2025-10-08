package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class k6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ a7 f98171d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f98172e;

    /* renamed from: f */
    public final /* synthetic */ sf2.y0 f98173f;

    public k6(a7 a7Var, c75.s0 s0Var, sf2.y0 y0Var) {
        this.f98171d = a7Var;
        this.f98172e = s0Var;
        this.f98173f = y0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedCommentLevel2Convert$onBindViewHolder$15$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CommentDrawerContract.NPresenter nPresenter = this.f98171d.f97350e;
        View itemView = this.f98172e.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        nPresenter.g0(itemView, this.f98173f);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentLevel2Convert$onBindViewHolder$15$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
