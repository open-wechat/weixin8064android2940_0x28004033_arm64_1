package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class jk0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f107093d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ mk0 f107094e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jk0(m82.h hVar, Continuation continuation, mk0 mk0Var) {
        super(2, continuation);
        this.f107093d = hVar;
        this.f107094e = mk0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new jk0(this.f107093d, continuation, this.f107094e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        jk0 jk0Var = (jk0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        jk0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ch0.j jVar = ((m82.a) ((m82.b) this.f107093d).f303333b).f303331a;
        if (jVar != null) {
            Context context = this.f107094e.f3734d.getContext();
            StringBuilder sb6 = new StringBuilder("\u64cd\u4f5c\u5931\u8d25: ");
            int i16 = jVar.f23798f;
            sb6.append(i16);
            tw4.u7.h(context, sb6.toString());
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveWishPanelPlug", "updateRewardWishList error: " + i16 + " msg: " + jVar.f23799g, null);
        }
        return oh5.f0.f319900a;
    }
}
