package cz4;

import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class q0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f207216d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f207217e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(s0 s0Var, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.f207216d = s0Var;
        this.f207217e = arrayList;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q0(this.f207216d, this.f207217e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        q0 q0Var = (q0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        q0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ArrayList arrayList = this.f207217e;
        s0 s0Var = this.f207216d;
        s0Var.I3(arrayList);
        s0Var.f207062h.setValue(yy4.k.f440621f);
        return oh5.f0.f319900a;
    }
}
