package com.tencent.mm.plugin.finder.feed;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class sf extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ m82.h f103144d;

    /* renamed from: e */
    public final /* synthetic */ wf f103145e;

    /* renamed from: f */
    public final /* synthetic */ String f103146f;

    /* renamed from: g */
    public final /* synthetic */ kotlin.jvm.internal.h0 f103147g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sf(m82.h hVar, Continuation continuation, wf wfVar, String str, kotlin.jvm.internal.h0 h0Var) {
        super(2, continuation);
        this.f103144d = hVar;
        this.f103145e = wfVar;
        this.f103146f = str;
        this.f103147g = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new sf(this.f103144d, continuation, this.f103145e, this.f103146f, this.f103147g);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        sf sfVar = (sf) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        sfVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f103144d).f303333b;
        com.tencent.mm.sdk.platformtools.m2.j(this.f103145e.f105114d, "getSongPlayDetailInfo fail songUniqueId: " + this.f103146f + " error: " + aVar2, null);
        this.f103147g.f292782d = null;
        return oh5.f0.f319900a;
    }
}
