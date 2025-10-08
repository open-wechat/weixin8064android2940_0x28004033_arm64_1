package rv2;

import com.tencent.mm.plugin.game.media.GameRecommendVideoFragment;
import com.tencent.mm.plugin.game.media.preview.GameVideoView;

/* loaded from: classes13.dex */
public final class f2 implements tv2.j0 {

    /* renamed from: a */
    public final /* synthetic */ GameRecommendVideoFragment f349816a;

    /* renamed from: b */
    public final /* synthetic */ GameVideoView f349817b;

    public f2(GameRecommendVideoFragment gameRecommendVideoFragment, GameVideoView gameVideoView) {
        this.f349816a = gameRecommendVideoFragment;
        this.f349817b = gameVideoView;
    }

    public final void a(boolean z16) {
        GameVideoView gameVideoView = this.f349817b;
        GameRecommendVideoFragment gameRecommendVideoFragment = this.f349816a;
        if (z16) {
            if (gameRecommendVideoFragment.f131634e == 0) {
                gameVideoView.setMute(true);
            }
            gameRecommendVideoFragment.f131638i = true;
            xu2.b bVar = gameRecommendVideoFragment.f131637h;
            kotlin.jvm.internal.o.d(bVar);
            bVar.f427677c.setVisibility(8);
        } else {
            xu2.b bVar2 = gameRecommendVideoFragment.f131637h;
            kotlin.jvm.internal.o.d(bVar2);
            bVar2.f427677c.setVisibility(0);
        }
        gameVideoView.setIsShowBasicControls(false);
    }
}
