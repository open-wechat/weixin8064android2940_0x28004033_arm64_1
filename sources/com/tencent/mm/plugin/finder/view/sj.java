package com.tencent.mm.plugin.finder.view;

import android.widget.ImageView;
import com.tencent.mm.plugin.finder.storage.f40;
import wq4.q04;

/* loaded from: classes2.dex */
public final class sj implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q04 f125017d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f125018e;

    public sj(q04 q04Var, ImageView imageView) {
        this.f125017d = q04Var;
        this.f125018e = imageView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        oe2.p1 p1Var = oe2.p1.f319052a;
        fj0.d dVarE = p1Var.e();
        q04 item = this.f125017d;
        kotlin.jvm.internal.o.f(item, "$item");
        gj0.c cVarB = dVarE.b(new oe2.d1(item, f40.f119621e, null, 4, null), p1Var.h(oe2.o1.f319025d));
        ImageView imageView = this.f125018e;
        kotlin.jvm.internal.o.f(imageView, "$imageView");
        cVarB.c(imageView);
    }
}
