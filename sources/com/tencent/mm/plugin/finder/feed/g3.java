package com.tencent.mm.plugin.finder.feed;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class g3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b7 f100923d;

    public g3(b7 b7Var) {
        this.f100923d = b7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/FinderCommentDrawerPresenter$commentErrorListener$1$callback$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) mVarC;
        tn2.n nVar = this.f100923d.f100482o;
        Context contextL = nVar != null ? nVar.l() : null;
        kotlin.jvm.internal.o.e(contextL, "null cannot be cast to non-null type android.app.Activity");
        j0Var.Jg((Activity) contextL, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/FinderCommentDrawerPresenter$commentErrorListener$1$callback$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
