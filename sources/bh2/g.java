package bh2;

import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class g extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f15911d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f15912e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(m82.h hVar, Continuation continuation, boolean z16) {
        super(2, continuation);
        this.f15911d = hVar;
        this.f15912e = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f15911d, continuation, this.f15912e);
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
        m2.j("NewSquarePreloadUtil", "preloadLiveSquareRecommendData: fail, isKaraPredict=" + this.f15912e + ", exception=" + ((m82.a) ((m82.b) this.f15911d).f303333b) + " currentRedObjectId=" + k.f15927h, null);
        return f0.f319900a;
    }
}
