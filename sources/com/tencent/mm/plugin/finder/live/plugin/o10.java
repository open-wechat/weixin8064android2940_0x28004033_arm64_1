package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.RelativeLayout;

/* loaded from: classes.dex */
public final class o10 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ v10 f107670d;

    public o10(v10 v10Var) {
        this.f107670d = v10Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v10 v10Var = this.f107670d;
        RelativeLayout relativeLayout = v10Var.f108609q;
        ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
        Context context = v10Var.f108609q.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        layoutParams.width = com.tencent.mm.plugin.finder.view.q7.b(context);
        relativeLayout.setLayoutParams(layoutParams);
    }
}
