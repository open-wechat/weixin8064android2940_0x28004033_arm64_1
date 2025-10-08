package we2;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class r extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f391403d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f391404e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(m82.h hVar, Continuation continuation, String str) {
        super(2, continuation);
        this.f391403d = hVar;
        this.f391404e = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r(this.f391403d, continuation, this.f391404e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        r rVar = (r) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        rVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m2.j(this.f391404e, "addSeeLater fail," + ((m82.a) ((m82.b) this.f391403d).f303333b).f303331a + '!', null);
        return oh5.f0.f319900a;
    }
}
