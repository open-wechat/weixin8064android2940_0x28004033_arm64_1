package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class uj0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f108561d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f108562e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ mk0 f108563f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uj0(m82.h hVar, Continuation continuation, boolean z16, mk0 mk0Var) {
        super(2, continuation);
        this.f108561d = hVar;
        this.f108562e = z16;
        this.f108563f = mk0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new uj0(this.f108561d, continuation, this.f108562e, this.f108563f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        uj0 uj0Var = (uj0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        uj0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ch0.j jVar = ((m82.a) ((m82.b) this.f108561d).f303333b).f303331a;
        if (jVar != null) {
            boolean z16 = this.f108562e;
            int i16 = jVar.f23798f;
            if (z16) {
                tw4.u7.h(this.f108563f.f3734d.getContext(), "\u64cd\u4f5c\u5931\u8d25: " + i16);
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveWishPanelPlug", "deleteRewardWishList error: " + i16 + " msg: " + jVar.f23799g, null);
        }
        return oh5.f0.f319900a;
    }
}
