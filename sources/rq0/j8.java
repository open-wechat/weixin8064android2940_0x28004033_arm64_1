package rq0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.PlaybackSession;
import com.tencent.maas.moviecomposing.SynthSpecWrapper;
import com.tencent.maas.moviecomposing.Timeline;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class j8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f348060d;

    /* renamed from: e, reason: collision with root package name */
    public Object f348061e;

    /* renamed from: f, reason: collision with root package name */
    public Object f348062f;

    /* renamed from: g, reason: collision with root package name */
    public Object f348063g;

    /* renamed from: h, reason: collision with root package name */
    public int f348064h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ SynthSpecWrapper f348065i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ y8 f348066m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Timeline f348067n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ MJTime f348068o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j8(SynthSpecWrapper synthSpecWrapper, y8 y8Var, Timeline timeline, MJTime mJTime, Continuation continuation) {
        super(2, continuation);
        this.f348065i = synthSpecWrapper;
        this.f348066m = y8Var;
        this.f348067n = timeline;
        this.f348068o = mJTime;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j8(this.f348065i, this.f348066m, this.f348067n, this.f348068o, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f348064h;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            SynthSpecWrapper synthSpecWrapper = this.f348065i;
            y8 y8Var = this.f348066m;
            Timeline timeline = this.f348067n;
            MJTime mJTime = this.f348068o;
            this.f348060d = synthSpecWrapper;
            this.f348061e = y8Var;
            this.f348062f = timeline;
            this.f348063g = mJTime;
            this.f348064h = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            if (synthSpecWrapper != null) {
                PlaybackSession playbackSession = y8Var.G;
                if (playbackSession != null) {
                    playbackSession.open(synthSpecWrapper, new g8(synthSpecWrapper, rVar));
                }
            } else {
                PlaybackSession playbackSession2 = y8Var.G;
                if (playbackSession2 != null) {
                    playbackSession2.openWithTimeline(timeline, mJTime, new h8(rVar));
                }
            }
            rVar.l(new i8(synthSpecWrapper, y8Var));
            if (rVar.i() == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
