package xm2;

import com.tencent.mm.plugin.finder.video.LiveFeedPlayerView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class da extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f424869d;

    /* renamed from: e */
    public final /* synthetic */ LiveFeedPlayerView f424870e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public da(LiveFeedPlayerView liveFeedPlayerView, Continuation continuation) {
        super(2, continuation);
        this.f424870e = liveFeedPlayerView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new da(this.f424870e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((da) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f424869d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            LiveFeedPlayerView liveFeedPlayerView = this.f424870e;
            xh0.w player = liveFeedPlayerView.getPlayer();
            if (player != null) {
                ca caVar = new ca(liveFeedPlayerView);
                this.f424869d = 1;
                xh0.t.b((xh0.t) player, caVar, this);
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
