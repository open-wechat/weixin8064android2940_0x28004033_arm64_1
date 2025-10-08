package oq0;

import com.tencent.maas.base.MJID;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes12.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f321388d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MJID f321389e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(n nVar, MJID mjid, Continuation continuation) {
        super(2, continuation);
        this.f321388d = nVar;
        this.f321389e = mjid;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f321388d, this.f321389e, continuation);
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
        qr0.j jVar = (qr0.j) this.f321388d.f321399a;
        jVar.getClass();
        MJID segmentID = this.f321389e;
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        jVar.f339200a.e(segmentID);
        return f0.f319900a;
    }
}
