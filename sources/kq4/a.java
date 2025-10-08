package kq4;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes.dex */
public final class a extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f293639d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f293640e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f293641f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(p pVar, h0 h0Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f293639d = pVar;
        this.f293640e = h0Var;
        this.f293641f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f293639d, this.f293640e, this.f293641f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        a aVar = (a) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        aVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f293639d.invoke(this.f293640e.f292782d, this.f293641f);
        return f0.f319900a;
    }
}
