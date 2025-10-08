package com.tencent.mm.plugin.finder.feed;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.cq1;

/* loaded from: classes3.dex */
public final class tf extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ m82.h f103217d;

    /* renamed from: e */
    public final /* synthetic */ wf f103218e;

    /* renamed from: f */
    public final /* synthetic */ String f103219f;

    /* renamed from: g */
    public final /* synthetic */ String f103220g;

    /* renamed from: h */
    public final /* synthetic */ kotlin.jvm.internal.h0 f103221h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tf(m82.h hVar, Continuation continuation, wf wfVar, String str, String str2, kotlin.jvm.internal.h0 h0Var) {
        super(2, continuation);
        this.f103217d = hVar;
        this.f103218e = wfVar;
        this.f103219f = str;
        this.f103220g = str2;
        this.f103221h = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new tf(this.f103217d, continuation, this.f103218e, this.f103219f, this.f103220g, this.f103221h);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        tf tfVar = (tf) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        tfVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        cq1 cq1Var = (cq1) ((m82.i) this.f103217d).f303345b;
        com.tencent.mm.sdk.platformtools.m2.j(this.f103218e.f105114d, "getSongPlayDetailInfo success sdkUserId: " + this.f103219f + " songUniqueId: " + this.f103220g, null);
        this.f103221h.f292782d = cq1Var.f396662d;
        return oh5.f0.f319900a;
    }
}
