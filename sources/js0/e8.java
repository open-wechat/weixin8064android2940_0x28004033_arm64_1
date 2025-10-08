package js0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class e8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f283473d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f283474e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f283475f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f283476g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e8(int i16, String str, int i17, kotlin.jvm.internal.f0 f0Var, Continuation continuation) {
        super(2, continuation);
        this.f283473d = i16;
        this.f283474e = str;
        this.f283475f = i17;
        this.f283476g = f0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e8(this.f283473d, this.f283474e, this.f283475f, this.f283476g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        e8 e8Var = (e8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        e8Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        bv4.m mVarC = bv4.n0.c(gs4.a.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        gs4.a.mh((gs4.a) mVarC, 34, this.f283473d, this.f283474e, this.f283475f, this.f283476g.f292775d, 0, 0L, 0L, 0L, 0L, 0, null, null, null, null, 32736, null);
        return oh5.f0.f319900a;
    }
}
