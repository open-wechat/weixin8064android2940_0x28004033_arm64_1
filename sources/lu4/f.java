package lu4;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ g f300769d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, Continuation continuation) {
        super(2, continuation);
        this.f300769d = gVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f300769d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        f fVar = (f) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        fVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        g gVar = this.f300769d;
        d74.d dVar = gVar.f300777m;
        if (dVar != null) {
            if (dVar != null) {
                dVar.setVideoCallback(null);
            }
            d74.d dVar2 = gVar.f300777m;
            if (dVar2 != null) {
                dVar2.stop();
            }
            List list = g.f300770p;
            d74.d dVar3 = gVar.f300777m;
            kotlin.jvm.internal.o.d(dVar3);
            list.add(dVar3);
            m2.j("MiscroMsg.PlayerState", "onForgotten recycler :" + list.size() + ' ', null);
        }
        return f0.f319900a;
    }
}
