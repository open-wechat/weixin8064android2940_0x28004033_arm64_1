package o01;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes.dex */
public final class a extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f315797d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f315798e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(com.tencent.mm.modelbase.f fVar, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f315797d = fVar;
        this.f315798e = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f315797d, this.f315798e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        a aVar = (a) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        aVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        StringBuilder sb6 = new StringBuilder("doCgi error: [");
        com.tencent.mm.modelbase.f fVar = this.f315797d;
        sb6.append(fVar.f66520a);
        sb6.append(':');
        sb6.append(fVar.f66521b);
        sb6.append(':');
        sb6.append(fVar.f66522c);
        sb6.append(']');
        m2.e("MicroMsg.AnalyseRcptInfoCgi", sb6.toString(), null);
        this.f315798e.invoke(null);
        return oh5.f0.f319900a;
    }
}
