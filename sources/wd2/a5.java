package wd2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class a5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f390796d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a5(m82.h hVar, Continuation continuation) {
        super(2, continuation);
        this.f390796d = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a5(this.f390796d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        a5 a5Var = (a5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        a5Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.e("FinderLiveVisitorAfterPagePlugin", "get live info failed " + ((m82.a) ((m82.b) this.f390796d).f303333b).f303331a, null);
        return oh5.f0.f319900a;
    }
}
