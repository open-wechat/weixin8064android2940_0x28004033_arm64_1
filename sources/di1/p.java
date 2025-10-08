package di1;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarBaseView;
import com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarViewRecommendMusicList;
import com.tencent.mm.sdk.platformtools.m2;
import f74.b6;
import f74.k8;
import gf5.jx;
import gf5.kb0;
import gf5.q20;
import gf5.vc0;
import java.util.ArrayList;
import pa0.e4;
import vj.g9;
import vj.h9;
import vj.i9;
import vj.j9;
import vj.la;

/* loaded from: classes9.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AudioPanelTaskBarViewRecommendMusicList f211671d;

    public p(AudioPanelTaskBarViewRecommendMusicList audioPanelTaskBarViewRecommendMusicList) {
        this.f211671d = audioPanelTaskBarViewRecommendMusicList;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ball/audio_panel/view/AudioPanelTaskBarViewRecommendMusicList$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = AudioPanelTaskBarViewRecommendMusicList.f87580z;
        AudioPanelTaskBarViewRecommendMusicList audioPanelTaskBarViewRecommendMusicList = this.f211671d;
        if (audioPanelTaskBarViewRecommendMusicList.t()) {
            bi1.a.f16232b.l2();
            AudioPanelTaskBarBaseView.l(audioPanelTaskBarViewRecommendMusicList, true, false, 2, null);
            jx jxVar = audioPanelTaskBarViewRecommendMusicList.f87586u;
            if (jxVar == null) {
                m2.e("MicroMsg.AudioPanelTaskBarViewRecommendMusicList", "jumpCategoryPage categoryItem is null", null);
            } else {
                q20 q20Var = audioPanelTaskBarViewRecommendMusicList.f87587v;
                if (q20Var != null && q20Var.f243531d == 1) {
                    m2.j("MicroMsg.AudioPanelTaskBarViewRecommendMusicList", "jumpCategoryPage categoryId: " + jxVar.c() + ", type: " + jxVar.f241433n, null);
                    x74.e eVar = new x74.e(null, 0, 5, false, null, null, 0, 0, false, false, null, 5, null, null, null, null, false, false, null, null, false, null, false, 8386555, null);
                    eVar.f421307m = Boolean.TRUE;
                    eVar.f421313s.f421319b = true;
                    h9 h9VarKa = ((k8) ((i9) bv4.n0.c(i9.class))).Ka();
                    Context context = audioPanelTaskBarViewRecommendMusicList.getContext();
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    kb0 kb0Var = audioPanelTaskBarViewRecommendMusicList.f87585t;
                    h9.c(h9VarKa, context, jxVar, kb0Var != null ? ph5.c0.d(kb0Var) : null, la.f383176e, vc0.TingScene_MediaControlCenter, eVar, new u(audioPanelTaskBarViewRecommendMusicList), null, null, null, false, 1920, null);
                    ((b6) ((g9) bv4.n0.c(g9.class))).ga(com.tencent.mm.plugin.appbrand.jsapi.pay.z.CTRL_INDEX, jxVar);
                } else {
                    m2.s("MicroMsg.AudioPanelTaskBarViewRecommendMusicList", "jumpCategoryPage not valid type", null);
                }
            }
            ((e4) ((j9) bv4.n0.c(j9.class))).f325950d = Boolean.TRUE;
            y84.a.f432916a.g("key_clicked_recommend", true);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/ball/audio_panel/view/AudioPanelTaskBarViewRecommendMusicList$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
