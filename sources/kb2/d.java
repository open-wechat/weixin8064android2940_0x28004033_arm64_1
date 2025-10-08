package kb2;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.nh1;

/* loaded from: classes.dex */
public final class d extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f288104d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f288105e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(m82.h hVar, Continuation continuation, s sVar) {
        super(2, continuation);
        this.f288104d = hVar;
        this.f288105e = sVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f288104d, continuation, this.f288105e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d dVar = (d) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        dVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m2.j("FinderLiveMicIntercomBo", "closeMicIntercom success currentSessionId: " + this.f288105e.f288135v + " rsp: " + ((nh1) ((m82.i) this.f288104d).f303345b).getString(3), null);
        return f0.f319900a;
    }
}
