package xm2;

import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.video.FinderLivePlayView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.jp1;

/* loaded from: classes9.dex */
public final class f3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f424901d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ jp1 f424902e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderLivePlayView f424903f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Long f424904g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f424905h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f3(jp1 jp1Var, FinderLivePlayView finderLivePlayView, Long l16, String str, Continuation continuation) {
        super(2, continuation);
        this.f424902e = jp1Var;
        this.f424903f = finderLivePlayView;
        this.f424904g = l16;
        this.f424905h = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f3(this.f424902e, this.f424903f, this.f424904g, this.f424905h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        FeedData feedData;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f424901d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293216c;
            e3 e3Var = new e3(this.f424904g, this.f424905h, this.f424902e, this.f424903f, null);
            this.f424901d = 1;
            obj = kotlinx.coroutines.l.g(o0Var, e3Var, this);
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
            ((com.tencent.mm.feature.finder.live.v4) bv4.n0.c(com.tencent.mm.feature.finder.live.v4.class)).Vc().S0(this.f424902e.getLong(0));
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePlayView", "charge live invalid!", null);
            FinderLivePlayView finderLivePlayView = this.f424903f;
            xh0.w txLivePlayer = finderLivePlayView.getTxLivePlayer();
            if (txLivePlayer != null) {
                xh0.w.s(txLivePlayer, false, false, false, 6, null);
            }
            finderLivePlayView.U();
            if (finderLivePlayView.isLiveFreeTimerInit && finderLivePlayView.getLiveFreeTimeManager().e()) {
                l62.k liveFreeTimeManager = finderLivePlayView.getLiveFreeTimeManager();
                ha haVar = finderLivePlayView.f122832n;
                l62.e.a(liveFreeTimeManager, (haVar == null || (feedData = haVar.f424940f) == null) ? 0L : feedData.getLiveId(), true, false, 4, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
