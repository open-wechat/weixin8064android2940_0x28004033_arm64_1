package eq4;

import com.tencent.mm.pluginsdk.ui.seekbar.FinderHeroSeekBarView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.x0;
import pp2.k4;

/* loaded from: classes12.dex */
public final class y extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f223235d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderHeroSeekBarView f223236e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(FinderHeroSeekBarView finderHeroSeekBarView, Continuation continuation) {
        super(2, continuation);
        this.f223236e = finderHeroSeekBarView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y(this.f223236e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        v videoPlayDurationProvider;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f223235d;
        if (i16 != 0 && i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        do {
            FinderHeroSeekBarView finderHeroSeekBarView = this.f223236e;
            if (!finderHeroSeekBarView.f180695u) {
                return oh5.f0.f319900a;
            }
            if (!finderHeroSeekBarView.f180690p && (videoPlayDurationProvider = this.f223236e.getVideoPlayDurationProvider()) != null) {
                k4 k4Var = ((mf2.b0) videoPlayDurationProvider).f304762a.f114486w;
                long currentPlayMs = k4Var != null ? k4Var.getCurrentPlayMs() : 0L;
                FinderHeroSeekBarView finderHeroSeekBarView2 = this.f223236e;
                int i17 = finderHeroSeekBarView2.f180685h;
                if (i17 <= 0) {
                    FinderHeroSeekBarView.e(finderHeroSeekBarView2, currentPlayMs);
                } else if (currentPlayMs >= (i17 * finderHeroSeekBarView2.f180684g) / 2500) {
                    FinderHeroSeekBarView.e(finderHeroSeekBarView2, currentPlayMs);
                    finderHeroSeekBarView2.f180685h = -1;
                }
            }
            this.f223235d = 1;
        } while (j1.b(16L, this) != aVar);
        return aVar;
    }
}
