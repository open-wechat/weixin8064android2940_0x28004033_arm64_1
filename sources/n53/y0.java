package n53;

import android.app.Activity;
import gf5.y30;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.km2;

/* loaded from: classes2.dex */
public final class y0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y30 f309023d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f309024e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(y30 y30Var, Activity activity, Continuation continuation) {
        super(2, continuation);
        this.f309023d = y30Var;
        this.f309024e = activity;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y0(this.f309023d, this.f309024e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        y0 y0Var = (y0) create((km2) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        y0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ah0.v.V(new x0(this.f309023d, this.f309024e));
        return oh5.f0.f319900a;
    }
}
