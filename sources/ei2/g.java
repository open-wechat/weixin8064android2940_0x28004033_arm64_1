package ei2;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class g extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f221549d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(m82.h hVar, Continuation continuation) {
        super(2, continuation);
        this.f221549d = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f221549d, continuation);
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
        m2.j("FinderLivePlayTogetherBottomBarUIC", "randomEnterLive: cgi fail, exception=" + ((m82.a) ((m82.b) this.f221549d).f303333b), null);
        return f0.f319900a;
    }
}
