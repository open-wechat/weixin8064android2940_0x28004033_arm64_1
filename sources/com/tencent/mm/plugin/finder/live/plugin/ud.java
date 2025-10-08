package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.View;

/* loaded from: classes3.dex */
public final class ud extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vf f108530d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ud(vf vfVar) {
        super(3);
        this.f108530d = vfVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        qb2.fd msg = (qb2.fd) obj;
        View likeRootView = (View) obj2;
        c75.r0 holder = (c75.r0) obj3;
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(likeRootView, "likeRootView");
        kotlin.jvm.internal.o.g(holder, "holder");
        vf vfVar = this.f108530d;
        vfVar.J1(false);
        if (likeRootView.getVisibility() == 0) {
            o62.u uVar = o62.u.f316865a;
            kotlinx.coroutines.x0 x0Var = holder.f20430d;
            tb2.e eVarS0 = vfVar.S0();
            Context context = vfVar.f3734d.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            uVar.k(x0Var, msg, likeRootView, eVarS0, context);
        }
        return oh5.f0.f319900a;
    }
}
