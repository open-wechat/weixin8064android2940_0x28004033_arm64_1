package wd2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class f5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f390873d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f5(m82.h hVar, Continuation continuation) {
        super(2, continuation);
        this.f390873d = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f5(this.f390873d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        f5 f5Var = (f5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        f5Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveVisitorAfterPagePlugin", "#requestFinderLiveEndNav bad size=" + ((m82.a) ((m82.b) this.f390873d).f303333b).f303331a, null);
        return oh5.f0.f319900a;
    }
}
