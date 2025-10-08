package tv2;

import com.tencent.mm.plugin.game.media.preview.GameVideoView;
import com.tencent.mm.pluginsdk.ui.CommonVideoView;
import com.tencent.mm.pluginsdk.ui.l1;

/* loaded from: classes4.dex */
public class d0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ GameVideoView f367238d;

    public d0(GameVideoView gameVideoView) {
        this.f367238d = gameVideoView;
    }

    @Override // java.lang.Runnable
    public void run() {
        l1 l1Var = this.f367238d.f131703e;
        if (l1Var instanceof CommonVideoView) {
            ((CommonVideoView) l1Var).A();
        }
    }
}
