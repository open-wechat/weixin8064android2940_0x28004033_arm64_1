package rq0;

import com.tencent.maas.model.time.MJTime;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class m7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y8 f348143d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MJTime f348144e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f348145f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m7(y8 y8Var, MJTime mJTime, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f348143d = y8Var;
        this.f348144e = mJTime;
        this.f348145f = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m7(this.f348143d, this.f348144e, this.f348145f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        y8 y8Var = this.f348143d;
        if (y8Var.e4()) {
            return kotlinx.coroutines.l.e(y8Var.f348522x, new l7(y8Var, this.f348144e, this.f348145f, null));
        }
        com.tencent.mm.sdk.platformtools.m2.s("MovieComp.PlaybackControlUIC", "clipSkimTo - not ready to play", null);
        return Boolean.FALSE;
    }
}
