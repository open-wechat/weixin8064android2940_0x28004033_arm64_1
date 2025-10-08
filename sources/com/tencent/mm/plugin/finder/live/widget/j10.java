package com.tencent.mm.plugin.finder.live.widget;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class j10 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k20 f112142d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f112143e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f112144f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j10(k20 k20Var, String str, int i16, Continuation continuation) {
        super(2, continuation);
        this.f112142d = k20Var;
        this.f112143e = str;
        this.f112144f = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j10(this.f112142d, this.f112143e, this.f112144f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j10) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        k20 k20Var = this.f112142d;
        qb2.dd ddVarV0 = k20Var.f112264c.V0();
        if (ddVarV0 == null) {
            return null;
        }
        ((qb2.e4) ddVarV0).P(System.currentTimeMillis(), new i10(k20Var, this.f112143e, this.f112144f));
        return oh5.f0.f319900a;
    }
}
