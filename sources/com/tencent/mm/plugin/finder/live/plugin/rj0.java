package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class rj0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f108120d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ mk0 f108121e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rj0(m82.h hVar, Continuation continuation, mk0 mk0Var) {
        super(2, continuation);
        this.f108120d = hVar;
        this.f108121e = mk0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new rj0(this.f108120d, continuation, this.f108121e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        rj0 rj0Var = (rj0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        rj0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ch0.j jVar = ((m82.a) ((m82.b) this.f108120d).f303333b).f303331a;
        if (jVar != null) {
            Context context = this.f108121e.f3734d.getContext();
            StringBuilder sb6 = new StringBuilder("\u64cd\u4f5c\u5931\u8d25: ");
            int i16 = jVar.f23798f;
            sb6.append(i16);
            tw4.u7.h(context, sb6.toString());
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveWishPanelPlug", "createRewardWishList error: " + i16 + " msg: " + jVar.f23799g, null);
        }
        return oh5.f0.f319900a;
    }
}
