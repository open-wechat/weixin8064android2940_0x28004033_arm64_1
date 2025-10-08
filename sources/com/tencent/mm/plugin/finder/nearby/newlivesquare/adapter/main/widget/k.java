package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.widget;

import com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.t4;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import oh5.f0;
import wq4.un3;

/* loaded from: classes3.dex */
public final class k extends vh5.l implements p {

    /* renamed from: d */
    public final /* synthetic */ l f115127d;

    /* renamed from: e */
    public final /* synthetic */ un3 f115128e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, un3 un3Var, Continuation continuation) {
        super(2, continuation);
        this.f115127d = lVar;
        this.f115128e = un3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f115127d, this.f115128e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        k kVar = (k) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        kVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        l lVar = this.f115127d;
        boolean z16 = lVar.f115131a.itemView.isShown() && lVar.f115131a.itemView.isAttachedToWindow();
        x0 x0Var = lVar.f115131a.f20430d;
        boolean z17 = x0Var != null && y0.h(x0Var);
        m2.j("LiveSquareShoppingWidget", "getHotAnimateConfig notify callback, isActive: " + z17 + " isAttachShow: " + z16, null);
        if (z17 && z16) {
            for (a aVar2 : lVar.f115137g) {
                un3 un3Var = this.f115128e;
                o.d(un3Var);
                ((t4) aVar2).a(un3Var);
            }
        }
        return f0.f319900a;
    }
}
