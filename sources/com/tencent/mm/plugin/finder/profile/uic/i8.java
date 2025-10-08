package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import android.widget.FrameLayout;

/* loaded from: classes2.dex */
public final class i8 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ lb f116912a;

    public i8(lb lbVar) {
        this.f116912a = lbVar;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            fk2.p pVar = fk2.p.f230534a;
            fk2.k kVar = fk2.p.f230540g;
            lb lbVar = this.f116912a;
            kVar.c(np2.c.e(lbVar.getContext()), "", lbVar.getUsername());
            fk2.k.b(kVar, lbVar.getContextObj(), 3L, null, 4, null);
            FrameLayout sendMsgBtn = lbVar.W3().M0;
            kotlin.jvm.internal.o.f(sendMsgBtn, "sendMsgBtn");
            s65.a1.h(sendMsgBtn, null);
        }
    }
}
