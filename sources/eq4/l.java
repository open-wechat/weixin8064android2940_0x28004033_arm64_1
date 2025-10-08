package eq4;

import com.tencent.mm.pluginsdk.ui.seekbar.ExpandableHeroSeekBarView;
import com.tencent.mm.pluginsdk.ui.seekbar.SuspendableHeroSeekBarView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.x0;

/* loaded from: classes4.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f223203d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ExpandableHeroSeekBarView f223204e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(ExpandableHeroSeekBarView expandableHeroSeekBarView, Continuation continuation) {
        super(2, continuation);
        this.f223204e = expandableHeroSeekBarView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f223204e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f223203d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f223203d = 1;
            if (j1.b(5000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        SuspendableHeroSeekBarView mediaControlBar = this.f223204e.getMediaControlBar();
        mediaControlBar.i(mediaControlBar.getLocal(), false);
        mediaControlBar.setJumpSeekAnimation(true);
        if (this.f223204e.isCollapseEnable) {
            this.f223204e.d(false, true);
        }
        return oh5.f0.f319900a;
    }
}
