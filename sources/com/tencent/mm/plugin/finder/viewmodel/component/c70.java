package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes2.dex */
public final class c70 implements s65.d1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderTabUIC f125954a;

    public c70(FinderTabUIC finderTabUIC) {
        this.f125954a = finderTabUIC;
    }

    @Override // s65.d1
    public void a(View view, MotionEvent e16) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(e16, "e");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTabUIC", "onDoubleClick", null);
        ((rd5.t0) rd5.t0.f344539d).B(new b70(this.f125954a));
        FinderTabUIC finderTabUIC = this.f125954a;
        po2.i iVarP3 = finderTabUIC.P3(finderTabUIC.O3());
        if (iVarP3 != null) {
            FinderTabUIC finderTabUIC2 = this.f125954a;
            ((po2.y) finderTabUIC2.S3()).c(finderTabUIC2.getActivity(), iVarP3);
        }
    }
}
