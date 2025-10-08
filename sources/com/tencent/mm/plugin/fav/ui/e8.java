package com.tencent.mm.plugin.fav.ui;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class e8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ p8 f95240d;

    /* renamed from: e */
    public final /* synthetic */ s7 f95241e;

    public e8(p8 p8Var, s7 s7Var) {
        this.f95240d = p8Var;
        this.f95241e = s7Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        View view = this.f95241e.f95758f;
        int iF = is4.a.f(view.getContext(), R.dimen.dv);
        this.f95240d.getClass();
        Object parent = view.getParent();
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.View");
        View view2 = (View) parent;
        view2.post(new a8(view, iF, view2));
    }
}
