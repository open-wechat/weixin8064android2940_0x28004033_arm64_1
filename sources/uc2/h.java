package uc2;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f372089d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f372090e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(m82.h hVar, Continuation continuation, a aVar) {
        super(2, continuation);
        this.f372089d = hVar;
        this.f372090e = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f372089d, continuation, this.f372090e);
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
        m82.a aVar2 = (m82.a) ((m82.b) this.f372089d).f303333b;
        StringBuilder sb6 = new StringBuilder("handleFaceResult verify fail: ");
        sb6.append(aVar2);
        sb6.append(" verifyData: ");
        a aVar3 = this.f372090e;
        sb6.append(aVar3);
        m2.j("FinderLiveRestrictConsumePlugin", sb6.toString(), null);
        aVar3.f372065d.invoke(Boolean.FALSE);
        return f0.f319900a;
    }
}
