package j52;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.gh1;

/* loaded from: classes.dex */
public final class u4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f277242d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ uc2.a f277243e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u4(m82.h hVar, Continuation continuation, uc2.a aVar) {
        super(2, continuation);
        this.f277242d = hVar;
        this.f277243e = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u4(this.f277242d, continuation, this.f277243e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        u4 u4Var = (u4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        u4Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        gh1 gh1Var = (gh1) ((m82.i) this.f277242d).f303345b;
        StringBuilder sb6 = new StringBuilder("handleFaceResult verify success is_passed: ");
        sb6.append(gh1Var.getBoolean(1));
        sb6.append(" verifyData: ");
        uc2.a aVar2 = this.f277243e;
        sb6.append(aVar2);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveRemindRestric", sb6.toString(), null);
        aVar2.f372065d.invoke(Boolean.valueOf(gh1Var.getBoolean(1)));
        return oh5.f0.f319900a;
    }
}
