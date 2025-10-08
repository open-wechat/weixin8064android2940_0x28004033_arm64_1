package rq0;

import com.tencent.maas.moviecomposing.PlaybackSession;
import com.tencent.maas.moviecomposing.VideoClipWrapper;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class f7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f347926d;

    /* renamed from: e, reason: collision with root package name */
    public Object f347927e;

    /* renamed from: f, reason: collision with root package name */
    public Object f347928f;

    /* renamed from: g, reason: collision with root package name */
    public Object f347929g;

    /* renamed from: h, reason: collision with root package name */
    public int f347930h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ y8 f347931i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ VideoClipWrapper f347932m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ ClipSegment f347933n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(y8 y8Var, VideoClipWrapper videoClipWrapper, ClipSegment clipSegment, Continuation continuation) {
        super(2, continuation);
        this.f347931i = y8Var;
        this.f347932m = videoClipWrapper;
        this.f347933n = clipSegment;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f7(this.f347931i, this.f347932m, this.f347933n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f347930h;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            PlaybackSession playbackSession = this.f347931i.G;
            if (playbackSession == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MovieComp.PlaybackControlUIC", "beginClipSkimming - playbackSession is null", null);
                this.f347931i.R = false;
                this.f347932m.a();
                return Boolean.FALSE;
            }
            VideoClipWrapper videoClipWrapper = this.f347932m;
            ClipSegment clipSegment = this.f347933n;
            y8 y8Var = this.f347931i;
            this.f347926d = playbackSession;
            this.f347927e = videoClipWrapper;
            this.f347928f = clipSegment;
            this.f347929g = y8Var;
            this.f347930h = 1;
            th5.n nVar = new th5.n(uh5.f.b(this));
            playbackSession.beginClipSkimming(videoClipWrapper, new e7(clipSegment, y8Var, videoClipWrapper, nVar));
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
