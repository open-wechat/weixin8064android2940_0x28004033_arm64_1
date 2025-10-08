package pq0;

import com.tencent.maas.base.MJID;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes12.dex */
public final class x extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f329863d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MJID f329864e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(a0 a0Var, MJID mjid, Continuation continuation) {
        super(2, continuation);
        this.f329863d = a0Var;
        this.f329864e = mjid;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x(this.f329863d, this.f329864e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        x xVar = (x) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        xVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f329863d.A.setValue(this.f329864e);
        return oh5.f0.f319900a;
    }
}
