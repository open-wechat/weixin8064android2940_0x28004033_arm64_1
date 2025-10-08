package sv2;

import android.widget.TextView;
import com.tencent.mm.plugin.game.media.background.GameFakeVideoUI;
import com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes13.dex */
public class f implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameFakeVideoUI f359358d;

    public f(GameFakeVideoUI gameFakeVideoUI) {
        this.f359358d = gameFakeVideoUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        int i16;
        GameFakeVideoUI gameFakeVideoUI = this.f359358d;
        if (!((VideoPlayerTextureView) gameFakeVideoUI.f131673f).isPlaying()) {
            return true;
        }
        int currentPosition = ((int) (gameFakeVideoUI.f131673f.getCurrentPosition() - gameFakeVideoUI.f131680p)) / 1000;
        TextView textView = gameFakeVideoUI.f131676i;
        if (textView == null || (i16 = gameFakeVideoUI.f131683s) <= 0) {
            return true;
        }
        int i17 = i16 - currentPosition;
        if (i17 < 0) {
            i17 = 0;
        }
        textView.setText(i17 + "\"");
        return true;
    }
}
