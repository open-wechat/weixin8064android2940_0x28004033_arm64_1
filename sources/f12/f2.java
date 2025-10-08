package f12;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.k62;

/* loaded from: classes7.dex */
public final class f2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f225485d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j2 f225486e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(m82.h hVar, Continuation continuation, j2 j2Var) {
        super(2, continuation);
        this.f225485d = hVar;
        this.f225486e = j2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f2(this.f225485d, continuation, this.f225486e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        f2 f2Var = (f2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        f2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        k62 k62Var = (k62) ((m82.i) this.f225485d).f303345b;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveQosReportService", "reportLoop: cgi success, report_interval=" + k62Var.getInteger(1), null);
        if (k62Var.getInteger(1) > 0) {
            this.f225486e.f225528g = k62Var.getInteger(1) * 1000;
        }
        return oh5.f0.f319900a;
    }
}
