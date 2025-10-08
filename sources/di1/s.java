package di1;

import com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarViewRecommendMusicList;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.kb0;
import gf5.q20;
import pa0.e4;
import vj.j9;

/* loaded from: classes9.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AudioPanelTaskBarViewRecommendMusicList f211677d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(AudioPanelTaskBarViewRecommendMusicList audioPanelTaskBarViewRecommendMusicList) {
        super(0);
        this.f211677d = audioPanelTaskBarViewRecommendMusicList;
    }

    @Override // di5.a
    public Object invoke() {
        kb0 kb0Var;
        byte[] bArrB;
        e4 e4Var = (e4) ((j9) bv4.n0.c(j9.class));
        if (e4Var.f325952f == null && (bArrB = y84.a.f432916a.b("key_taskbar_recommend_data")) != null) {
            q20 q20Var = new q20();
            q20Var.parseFrom(bArrB);
            e4Var.f325952f = q20Var;
        }
        q20 q20Var2 = e4Var.f325952f;
        AudioPanelTaskBarViewRecommendMusicList audioPanelTaskBarViewRecommendMusicList = this.f211677d;
        AudioPanelTaskBarViewRecommendMusicList.q(audioPanelTaskBarViewRecommendMusicList, q20Var2);
        ((e4) ((j9) bv4.n0.c(j9.class))).getClass();
        byte[] bArrB2 = y84.a.f432916a.b("key_task_bar_play_item");
        if (bArrB2 != null) {
            kb0Var = new kb0();
            kb0Var.parseFrom(bArrB2);
        } else {
            kb0Var = null;
        }
        audioPanelTaskBarViewRecommendMusicList.f87585t = kb0Var;
        m2.j("MicroMsg.AudioPanelTaskBarViewRecommendMusicList", "initLocalRecommendData categoryItem: %s, playingItem: %s", audioPanelTaskBarViewRecommendMusicList.f87586u, kb0Var);
        ah0.v.V(new r(audioPanelTaskBarViewRecommendMusicList));
        return oh5.f0.f319900a;
    }
}
