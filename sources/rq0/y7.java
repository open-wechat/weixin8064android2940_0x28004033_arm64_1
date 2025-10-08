package rq0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.SynthSpecWrapper;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class y7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y8 f348515d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f348516e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SynthSpecWrapper f348517f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MJTime f348518g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f348519h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y7(y8 y8Var, boolean z16, SynthSpecWrapper synthSpecWrapper, MJTime mJTime, boolean z17, Continuation continuation) {
        super(2, continuation);
        this.f348515d = y8Var;
        this.f348516e = z16;
        this.f348517f = synthSpecWrapper;
        this.f348518g = mJTime;
        this.f348519h = z17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y7(this.f348515d, this.f348516e, this.f348517f, this.f348518g, this.f348519h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        boolean zBooleanValue;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        y8 y8Var = this.f348515d;
        if (!y8Var.e4() && this.f348516e) {
            com.tencent.mm.sdk.platformtools.m2.e("MovieComp.PlaybackControlUIC", "commitUpdate - state is not ready to play. state:" + y8Var.A.getValue(), null);
            return Boolean.FALSE;
        }
        try {
            y8 y8Var2 = this.f348515d;
            zBooleanValue = ((Boolean) kotlinx.coroutines.l.e(y8Var2.f348522x, new x7(y8Var2, this.f348517f, this.f348518g, this.f348519h, null))).booleanValue();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MovieComp.PlaybackControlUIC", "commitUpdate - failed:" + e16.getMessage(), e16);
            zBooleanValue = false;
        }
        return Boolean.valueOf(zBooleanValue);
    }
}
