package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.view.View;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes2.dex */
public final class n extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f114890a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WxRecyclerView f114891b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ug2.c f114892c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f114893d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f114894e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f114895f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.p f114896g;

    public n(t tVar, WxRecyclerView wxRecyclerView, ug2.c cVar, boolean z16, kotlin.jvm.internal.h0 h0Var, c75.s0 s0Var, di5.p pVar) {
        this.f114890a = tVar;
        this.f114891b = wxRecyclerView;
        this.f114892c = cVar;
        this.f114893d = z16;
        this.f114894e = h0Var;
        this.f114895f = s0Var;
        this.f114896g = pVar;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        String str = this.f114890a.f114997h;
        StringBuilder sb6 = new StringBuilder("bindAggregationCardRecyclerView isExposed: ");
        sb6.append(z16);
        sb6.append(", curCardId: ");
        sb6.append(this.f114891b.getTag());
        sb6.append(" cardId: ");
        ug2.c cVar = this.f114892c;
        sb6.append(cVar.f372832d.f415822d);
        sb6.append(" loopIndex: ");
        sb6.append(cVar.f372834f);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        kotlin.jvm.internal.h0 h0Var = this.f114894e;
        if (!z16 || !this.f114893d) {
            kotlinx.coroutines.q2 q2Var = (kotlinx.coroutines.q2) h0Var.f292782d;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
                return;
            }
            return;
        }
        kotlinx.coroutines.q2 q2Var2 = (kotlinx.coroutines.q2) h0Var.f292782d;
        if (q2Var2 != null) {
            kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
        }
        kotlinx.coroutines.x0 x0Var = this.f114895f.f20430d;
        h0Var.f292782d = x0Var != null ? kotlinx.coroutines.l.d(x0Var, null, null, new m(this.f114896g, null), 3, null) : null;
    }
}
