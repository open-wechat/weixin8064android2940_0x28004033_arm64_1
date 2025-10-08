package pp0;

import com.tencent.maas.base.MJID;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import np0.j2;
import oh5.f0;

/* loaded from: classes6.dex */
public final class h extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f329359d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MJID f329360e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(o oVar, MJID mjid, Continuation continuation) {
        super(2, continuation);
        this.f329359d = oVar;
        this.f329360e = mjid;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f329359d, this.f329360e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        h hVar = (h) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        hVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        j2.z4((j2) ((oh5.n) this.f329359d.E).getValue(), null, this.f329360e, null, 5, null);
        return f0.f319900a;
    }
}
