package com.tencent.mm.plugin.finder.view;

import android.widget.ImageView;
import com.tencent.mm.plugin.finder.storage.f40;
import wq4.q04;

/* loaded from: classes2.dex */
public final class tj implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q04 f125089d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f125090e;

    public tj(q04 q04Var, ImageView imageView) {
        this.f125089d = q04Var;
        this.f125090e = imageView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        oe2.p1 p1Var = oe2.p1.f319052a;
        fj0.d dVarB = p1Var.b();
        q04 item = this.f125089d;
        kotlin.jvm.internal.o.f(item, "$item");
        gj0.c cVarB = dVarB.b(new oe2.d1(item, f40.f119622f, null, 4, null), p1Var.h(oe2.o1.f319025d));
        ImageView bgView = this.f125090e;
        kotlin.jvm.internal.o.f(bgView, "$bgView");
        cVarB.c(bgView);
    }
}
