package rq0;

import com.tencent.maas.model.time.MJTime;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class q8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y8 f348287d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MJTime f348288e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f348289f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f348290g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q8(y8 y8Var, MJTime mJTime, long j16, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f348287d = y8Var;
        this.f348288e = mJTime;
        this.f348289f = j16;
        this.f348290g = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q8(this.f348287d, this.f348288e, this.f348289f, this.f348290g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        if (!this.f348287d.e4()) {
            return Boolean.FALSE;
        }
        y8 y8Var = this.f348287d;
        return kotlinx.coroutines.l.e(y8Var.f348522x, new p8(y8Var, this.f348288e, this.f348289f, this.f348290g, null));
    }
}
