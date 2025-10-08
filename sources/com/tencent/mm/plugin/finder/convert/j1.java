package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract;
import com.tencent.mm.plugin.finder.storage.a20;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class j1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CommentDrawerContract.NPresenter f98058d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sf2.y0 f98059e;

    public j1(CommentDrawerContract.NPresenter nPresenter, sf2.y0 y0Var) {
        this.f98058d = nPresenter;
        this.f98059e = y0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderCommentConvert$setCommentImage$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bv4.m mVarC = bv4.n0.c(ap.i.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        a20 a20Var = a20.f118939a;
        boolean zBooleanValue = ((Boolean) ((o32.g) ((oh5.n) a20.f119275w6).getValue()).p()).booleanValue();
        sf2.y0 y0Var = this.f98059e;
        CommentDrawerContract.NPresenter nPresenter = this.f98058d;
        if (zBooleanValue) {
            kotlin.jvm.internal.o.d(view);
            nPresenter.Z(view, y0Var);
        } else {
            kotlin.jvm.internal.o.d(view);
            nPresenter.w(view, y0Var);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderCommentConvert$setCommentImage$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
