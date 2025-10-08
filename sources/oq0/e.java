package oq0;

import com.tencent.maas.base.MJID;
import com.tencent.maas.moviecomposing.m0;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import pq0.a0;

/* loaded from: classes12.dex */
public final class e extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ClipSegment f321370d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f321371e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MJID f321372f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(ClipSegment clipSegment, g gVar, MJID mjid, Continuation continuation) {
        super(2, continuation);
        this.f321370d = clipSegment;
        this.f321371e = gVar;
        this.f321372f = mjid;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f321370d, this.f321371e, this.f321372f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        e eVar = (e) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        eVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        g gVar = this.f321371e;
        m0 m0VarC = m0.c(this.f321370d, gVar.f321377b, true);
        a0 a0Var = gVar.f321376a;
        a0Var.getClass();
        MJID segmentID = this.f321372f;
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        a0Var.D.put(segmentID, m0VarC);
        gVar.b(segmentID);
        return f0.f319900a;
    }
}
