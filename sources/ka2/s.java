package ka2;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.c0;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f287981d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c0 f287982e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(m82.h hVar, Continuation continuation, c0 c0Var) {
        super(2, continuation);
        this.f287981d = hVar;
        this.f287982e = c0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s(this.f287981d, continuation, this.f287982e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        s sVar = (s) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        sVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m2.j("FinderLiveMicCoverPlugin", "updateMicSeatInfo success", null);
        this.f287982e.f292771d = true;
        return f0.f319900a;
    }
}
