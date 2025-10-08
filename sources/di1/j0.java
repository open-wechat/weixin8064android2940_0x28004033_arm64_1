package di1;

import com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarViewRecommendV2;
import com.tencent.mm.sdk.platformtools.m2;
import pa0.n3;
import vj.x8;
import vj.y8;
import wq4.a64;

/* loaded from: classes9.dex */
public final class j0 implements x8 {

    /* renamed from: a */
    public final /* synthetic */ AudioPanelTaskBarViewRecommendV2 f211652a;

    public j0(AudioPanelTaskBarViewRecommendV2 audioPanelTaskBarViewRecommendV2) {
        this.f211652a = audioPanelTaskBarViewRecommendV2;
    }

    public void a(a64 a64Var) {
        StringBuilder sb6 = new StringBuilder("onSyncResult headerOpen: false, isBackground: ");
        int i16 = AudioPanelTaskBarViewRecommendV2.B;
        AudioPanelTaskBarViewRecommendV2 audioPanelTaskBarViewRecommendV2 = this.f211652a;
        audioPanelTaskBarViewRecommendV2.getClass();
        sb6.append(audioPanelTaskBarViewRecommendV2.f87597v);
        sb6.append(", syncItem: ");
        sb6.append(a64Var != null ? a64Var.f394490d : null);
        m2.j("MicroMsg.AudioPanelTaskBarViewRecommendV2", sb6.toString(), null);
        audioPanelTaskBarViewRecommendV2.f87599x = a64Var != null ? a64Var.f394490d : null;
        n3 n3Var = (n3) ((y8) bv4.n0.c(y8.class));
        String strE = n3Var.f326034f;
        if (strE == null) {
            strE = y84.a.f432916a.e("ting_listen_sync_session_buffer", null);
            n3Var.f326034f = strE;
        }
        audioPanelTaskBarViewRecommendV2.f87600y = strE;
        ah0.v.V(new m0(audioPanelTaskBarViewRecommendV2));
    }
}
