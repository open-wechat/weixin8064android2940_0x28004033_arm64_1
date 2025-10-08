package rv2;

import com.tencent.mm.plugin.game.media.GameRecommendVideoFragment;
import com.tencent.mm.plugin.game.media.preview.GameVideoView;

/* loaded from: classes13.dex */
public final class i2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ GameRecommendVideoFragment f349843d;

    public i2(GameRecommendVideoFragment gameRecommendVideoFragment) {
        this.f349843d = gameRecommendVideoFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        GameVideoView gameVideoView;
        GameVideoView gameVideoView2;
        int i16 = GameRecommendVideoFragment.f131632n;
        GameRecommendVideoFragment gameRecommendVideoFragment = this.f349843d;
        if (gameRecommendVideoFragment.f131638i) {
            return;
        }
        xu2.b bVar = gameRecommendVideoFragment.f131637h;
        if (bVar != null && (gameVideoView2 = bVar.f427678d) != null) {
            gameVideoView2.start();
        }
        xu2.b bVar2 = gameRecommendVideoFragment.f131637h;
        if (bVar2 == null || (gameVideoView = bVar2.f427678d) == null) {
            return;
        }
        gameVideoView.play();
    }
}
