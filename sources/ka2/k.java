package ka2;

import ch0.j;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f287953d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f287954e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(m82.h hVar, Continuation continuation, di5.l lVar) {
        super(2, continuation);
        this.f287953d = hVar;
        this.f287954e = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f287953d, continuation, this.f287954e);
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
        String message;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f287953d).f303333b;
        j jVar = aVar2.f303331a;
        int i16 = jVar != null ? jVar.f23798f : -1;
        if (jVar == null || (message = jVar.getMessage()) == null) {
            message = "";
        }
        j jVar2 = aVar2.f303331a;
        m2.j("FinderLiveMicCoverPlugin", "opChangeLiveMode fail, errCode: " + i16 + " errType: " + (jVar2 != null ? jVar2.f23797e : -1) + " errMsg: " + message, null);
        di5.l lVar = this.f287954e;
        if (lVar != null) {
            lVar.invoke(Boolean.FALSE);
        }
        return f0.f319900a;
    }
}
