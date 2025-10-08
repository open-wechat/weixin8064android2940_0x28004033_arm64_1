package xq0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class p0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.p f426616d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f426617e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e1 f426618f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(di5.p pVar, boolean z16, e1 e1Var, Continuation continuation) {
        super(2, continuation);
        this.f426616d = pVar;
        this.f426617e = z16;
        this.f426618f = e1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p0(this.f426616d, this.f426617e, this.f426618f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        p0 p0Var = (p0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        p0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f426616d.invoke(Boolean.valueOf(this.f426617e), Boolean.valueOf(this.f426618f.f426318c));
        return oh5.f0.f319900a;
    }
}
