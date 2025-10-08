package u52;

import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.m11;

/* loaded from: classes9.dex */
public final class g extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ m82.h f370099d;

    /* renamed from: e */
    public final /* synthetic */ o f370100e;

    /* renamed from: f */
    public final /* synthetic */ h0 f370101f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(m82.h hVar, Continuation continuation, o oVar, h0 h0Var) {
        super(2, continuation);
        this.f370099d = hVar;
        this.f370100e = oVar;
        this.f370101f = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f370099d, continuation, this.f370100e, this.f370101f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        g gVar = (g) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        gVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        FinderObject finderObject = (FinderObject) ((m11) ((m82.i) this.f370099d).f303345b).getCustom(1);
        if (finderObject != null) {
            m2.j(this.f370100e.f370119c, "got finderObject " + finderObject.getId(), null);
            this.f370101f.f292782d = finderObject;
        }
        return f0.f319900a;
    }
}
