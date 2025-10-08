package rq0;

import com.tencent.maas.moviecomposing.PlaybackSession;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class r7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f348308d;

    /* renamed from: e, reason: collision with root package name */
    public Object f348309e;

    /* renamed from: f, reason: collision with root package name */
    public int f348310f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y8 f348311g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r7(y8 y8Var, Continuation continuation) {
        super(2, continuation);
        this.f348311g = y8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r7(this.f348311g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f348310f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            PlaybackSession playbackSession = this.f348311g.G;
            if (playbackSession == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MovieComp.PlaybackControlUIC", "endClipSkimming - playbackSession is null", null);
                this.f348311g.R = false;
                return Boolean.FALSE;
            }
            y8 y8Var = this.f348311g;
            this.f348308d = playbackSession;
            this.f348309e = y8Var;
            this.f348310f = 1;
            th5.n nVar = new th5.n(uh5.f.b(this));
            playbackSession.endClipSkimming(new q7(nVar, y8Var));
            obj = nVar.a();
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
