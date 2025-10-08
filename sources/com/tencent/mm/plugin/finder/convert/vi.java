package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class vi implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xi f99089d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f99090e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f99091f;

    public vi(xi xiVar, kotlin.jvm.internal.c0 c0Var, RecyclerView recyclerView) {
        this.f99089d = xiVar;
        this.f99090e = c0Var;
        this.f99091f = recyclerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xi xiVar = this.f99089d;
        View view = xiVar.f99257g;
        if (view != null) {
            kotlin.jvm.internal.c0 c0Var = this.f99090e;
            if (c0Var.f292771d || !view.getGlobalVisibleRect(xiVar.f99255e) || xiVar.f99255e.height() < view.getHeight() || view.getHeight() <= 0) {
                c0Var.f292771d = false;
                return;
            }
            Context context = this.f99091f.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            boolean z16 = np2.c.e(context).length() > 0;
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr = new Object[3];
            objArr[0] = 1;
            objArr[1] = Integer.valueOf(z16 ? 1 : 2);
            objArr[2] = 2;
            g0Var.c(20971, objArr);
            c0Var.f292771d = true;
        }
    }
}
