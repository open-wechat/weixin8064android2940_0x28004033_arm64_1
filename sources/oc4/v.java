package oc4;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.x0;

/* loaded from: classes4.dex */
public final class v extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f317911d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f317912e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f317913f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f0 f317914g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(int i16, String str, int i17, f0 f0Var, Continuation continuation) {
        super(2, continuation);
        this.f317911d = i16;
        this.f317912e = str;
        this.f317913f = i17;
        this.f317914g = f0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v(this.f317911d, this.f317912e, this.f317913f, this.f317914g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        v vVar = (v) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        vVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        qc4.g.f335536a.a(this.f317911d, this.f317912e, this.f317913f, this.f317914g.f292775d);
        return oh5.f0.f319900a;
    }
}
