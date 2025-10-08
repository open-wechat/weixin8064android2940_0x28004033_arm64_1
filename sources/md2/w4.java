package md2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class w4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f304275d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f304276e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w4(m82.h hVar, Continuation continuation, boolean z16) {
        super(2, continuation);
        this.f304275d = hVar;
        this.f304276e = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w4(this.f304275d, continuation, this.f304276e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        w4 w4Var = (w4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        w4Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j("QuotaUtil", "updateQuotaMoneySetting success " + this.f304276e, null);
        return oh5.f0.f319900a;
    }
}
