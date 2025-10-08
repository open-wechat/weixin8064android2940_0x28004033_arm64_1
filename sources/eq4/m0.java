package eq4;

import com.tencent.mm.pluginsdk.ui.seekbar.HeroSeekBarView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.x0;

/* loaded from: classes12.dex */
public final class m0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f223209d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ HeroSeekBarView f223210e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(HeroSeekBarView heroSeekBarView, Continuation continuation) {
        super(2, continuation);
        this.f223210e = heroSeekBarView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m0(this.f223210e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        h0 videoPlayDurationProvider;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f223209d;
        if (i16 != 0 && i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        do {
            HeroSeekBarView heroSeekBarView = this.f223210e;
            if (!heroSeekBarView.isSeekBarActive) {
                return oh5.f0.f319900a;
            }
            if (!heroSeekBarView.getUserTouching() && (videoPlayDurationProvider = heroSeekBarView.getVideoPlayDurationProvider()) != null) {
                long jA = videoPlayDurationProvider.a();
                if (heroSeekBarView.getUserSeekProgress() <= 0) {
                    HeroSeekBarView.a(heroSeekBarView, jA);
                } else if (jA >= heroSeekBarView.c(heroSeekBarView.getUserSeekProgress())) {
                    HeroSeekBarView.a(heroSeekBarView, jA);
                    heroSeekBarView.setUserSeekProgress(-1);
                }
            }
            this.f223209d = 1;
        } while (j1.b(16L, this) != aVar);
        return aVar;
    }
}
