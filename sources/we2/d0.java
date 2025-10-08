package we2;

import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import s65.q1;

/* loaded from: classes.dex */
public final class d0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f391290d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ oh5.l f391291e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BaseFeedLoader f391292f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q1 f391293g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f391294h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(m82.h hVar, Continuation continuation, oh5.l lVar, BaseFeedLoader baseFeedLoader, q1 q1Var, String str) {
        super(2, continuation);
        this.f391290d = hVar;
        this.f391291e = lVar;
        this.f391292f = baseFeedLoader;
        this.f391293g = q1Var;
        this.f391294h = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d0(this.f391290d, continuation, this.f391291e, this.f391292f, this.f391293g, this.f391294h);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d0 d0Var = (d0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        d0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ah0.v.V(new a0(this.f391291e, this.f391292f, this.f391293g, this.f391294h));
        return oh5.f0.f319900a;
    }
}
