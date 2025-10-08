package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderMediaLayout;

/* loaded from: classes2.dex */
public final class d4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f4 f126060d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f126061e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderMediaLayout f126062f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d4(f4 f4Var, di5.l lVar, FinderMediaLayout finderMediaLayout) {
        super(1);
        this.f126060d = f4Var;
        this.f126061e = lVar;
        this.f126062f = finderMediaLayout;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        w65.d it = (w65.d) obj;
        kotlin.jvm.internal.o.g(it, "it");
        f4 f4Var = this.f126060d;
        c75.s0 s0Var = f4Var.f126292i;
        FinderMediaLayout finderMediaLayout = s0Var != null ? (FinderMediaLayout) s0Var.n(R.id.fs6) : null;
        if (finderMediaLayout == null) {
            com.tencent.mm.sdk.platformtools.m2.s("FinderAnimateVideoviewUIC", "removeMediaMask return for null.", null);
        } else {
            finderMediaLayout.removeView(f4Var.f126294n);
        }
        this.f126061e.invoke(it);
        this.f126062f.clearAnimation();
        di5.a aVar = f4Var.f126305y;
        if (aVar != null) {
            aVar.invoke();
        }
        f4Var.f126305y = null;
        return oh5.f0.f319900a;
    }
}
