package oc4;

import gl.p0;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f317883d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p0 f317884e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(String str, p0 p0Var, Continuation continuation) {
        super(2, continuation);
        this.f317883d = str;
        this.f317884e = p0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f317883d, this.f317884e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        k kVar = (k) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        kVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        qc4.g.f335536a.a(8, this.f317883d, this.f317884e.field_work_type, 4002);
        return f0.f319900a;
    }
}
