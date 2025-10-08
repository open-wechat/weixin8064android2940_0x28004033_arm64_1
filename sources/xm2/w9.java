package xm2;

import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.video.LiveFeedPlayerView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.jp1;

/* loaded from: classes9.dex */
public final class w9 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f425260d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ jp1 f425261e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LiveFeedPlayerView f425262f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Long f425263g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f425264h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w9(jp1 jp1Var, LiveFeedPlayerView liveFeedPlayerView, Long l16, String str, Continuation continuation) {
        super(2, continuation);
        this.f425261e = jp1Var;
        this.f425262f = liveFeedPlayerView;
        this.f425263g = l16;
        this.f425264h = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w9(this.f425261e, this.f425262f, this.f425263g, this.f425264h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        FeedData feedData;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f425260d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293216c;
            v9 v9Var = new v9(this.f425263g, this.f425264h, this.f425261e, this.f425262f, null);
            this.f425260d = 1;
            obj = kotlinx.coroutines.l.g(o0Var, v9Var, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            ((com.tencent.mm.feature.finder.live.v4) bv4.n0.c(com.tencent.mm.feature.finder.live.v4.class)).Vc().S0(this.f425261e.getLong(0));
            com.tencent.mm.sdk.platformtools.m2.j("LiveFeedPlayerView", "charge live invalid!", null);
            LiveFeedPlayerView liveFeedPlayerView = this.f425262f;
            xh0.w player = liveFeedPlayerView.getPlayer();
            if (player != null) {
                xh0.w.s(player, false, false, false, 6, null);
            }
            liveFeedPlayerView.X();
            if (liveFeedPlayerView.N && liveFeedPlayerView.getLiveFreeTimeManager().e()) {
                l62.k liveFreeTimeManager = liveFeedPlayerView.getLiveFreeTimeManager();
                ha haVar = liveFeedPlayerView.f122982y;
                l62.e.a(liveFreeTimeManager, (haVar == null || (feedData = haVar.f424940f) == null) ? 0L : feedData.getLiveId(), true, false, 4, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
