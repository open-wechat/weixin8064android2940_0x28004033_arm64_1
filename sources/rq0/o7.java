package rq0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.SynthSpecWrapper;
import com.tencent.maas.moviecomposing.Timeline;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class o7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f348219d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y8 f348220e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Timeline f348221f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MJTime f348222g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f348223h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o7(y8 y8Var, Timeline timeline, MJTime mJTime, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f348220e = y8Var;
        this.f348221f = timeline;
        this.f348222g = mJTime;
        this.f348223h = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o7(this.f348220e, this.f348221f, this.f348222g, this.f348223h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f348219d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.f348220e.B == b7.f347809h) {
                com.tencent.mm.sdk.platformtools.m2.s("MovieComp.PlaybackControlUIC", "commitUpdate - state is Playing", null);
                y8 y8Var = this.f348220e;
                this.f348219d = 1;
                if (y8.k4(y8Var, false, this, 1, null) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                if (i16 == 2) {
                    ResultKt.throwOnFailure(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Timeline timeline = this.f348221f;
        if (timeline != null) {
            this.f348220e.f348520J = timeline;
        }
        Timeline timeline2 = this.f348220e.f348520J;
        if (timeline2 == null) {
            timeline2 = this.f348221f;
        }
        if (timeline2 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MovieComp.PlaybackControlUIC", "commitUpdate - timeline is null", null);
            return Boolean.FALSE;
        }
        SynthSpecWrapper synthSpecWrapperN = timeline2.n(this.f348221f != null);
        if (synthSpecWrapperN == null) {
            return Boolean.FALSE;
        }
        y8 y8Var2 = this.f348220e;
        MJTime mJTime = this.f348222g;
        boolean z16 = this.f348223h;
        this.f348219d = 2;
        y8Var2.getClass();
        obj = kotlinx.coroutines.l.g(y8Var2.f348523y, new y7(y8Var2, true, synthSpecWrapperN, mJTime, z16, null), this);
        return obj == aVar ? aVar : obj;
    }
}
