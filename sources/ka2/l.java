package ka2;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f287955d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f287956e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m82.h hVar, Continuation continuation, di5.l lVar) {
        super(2, continuation);
        this.f287955d = hVar;
        this.f287956e = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f287955d, continuation, this.f287956e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        l lVar = (l) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        lVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m2.j("FinderLiveMicCoverPlugin", "opChangeLiveMode success", null);
        di5.l lVar = this.f287956e;
        if (lVar != null) {
            lVar.invoke(Boolean.TRUE);
        }
        return f0.f319900a;
    }
}
