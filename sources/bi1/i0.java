package bi1;

import com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarBaseView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import di1.n1;
import f74.a5;
import gf5.kb0;

/* loaded from: classes9.dex */
public final class i0 implements a5 {
    @Override // f74.a5
    public void a(int i16, kb0 kb0Var) {
        m2.j("MicroMsg.AudioPanelTaskBarController", "audioPanelTaskBar MusicPlayerEvent.callback event: " + i16, null);
        if (i16 == 1 || i16 == 3 || i16 == 4 || i16 == 5 || i16 == 6 || i16 == 11 || i16 == 12) {
            if (i16 == 3) {
                s0 s0Var = s0.f16295a;
                s0.f16297c = false;
                r4 r4Var = s0.f16296b;
                if (r4Var != null) {
                    r4Var.putBoolean("key_clear_data_flag", false);
                }
            }
            n1 n1Var = r0.f16283b;
            if (n1Var != null) {
                ((AudioPanelTaskBarBaseView) n1Var).o();
            }
        }
    }
}
