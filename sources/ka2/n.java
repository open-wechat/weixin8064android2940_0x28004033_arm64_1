package ka2;

import ch0.j;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.c0;
import kotlinx.coroutines.x0;
import oh5.f0;
import tw4.u7;

/* loaded from: classes.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f287963d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c0 f287964e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w f287965f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(m82.h hVar, Continuation continuation, c0 c0Var, w wVar) {
        super(2, continuation);
        this.f287963d = hVar;
        this.f287964e = c0Var;
        this.f287965f = wVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f287963d, continuation, this.f287964e, this.f287965f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        n nVar = (n) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        nVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String message;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f287963d).f303333b;
        j jVar = aVar2.f303331a;
        int i16 = jVar != null ? jVar.f23798f : -1;
        if (jVar == null || (message = jVar.getMessage()) == null) {
            message = "";
        }
        j jVar2 = aVar2.f303331a;
        int i17 = jVar2 != null ? jVar2.f23797e : -1;
        this.f287964e.f292771d = false;
        m2.j("FinderLiveMicCoverPlugin", "opMicConfig fail, errCode: " + i16 + " errType: " + i17 + " errMsg: " + message, null);
        if (message.length() > 0) {
            u7.m(this.f287965f.f3734d.getContext(), message);
        }
        return f0.f319900a;
    }
}
