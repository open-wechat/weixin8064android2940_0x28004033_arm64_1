package di1;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarViewRecommendV2;
import com.tencent.mm.sdk.platformtools.a3;
import f74.k8;
import f74.u7;
import gf5.vc0;
import java.util.ArrayList;
import vj.h9;
import vj.i9;
import wq4.y54;

/* loaded from: classes9.dex */
public final class h0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AudioPanelTaskBarViewRecommendV2 f211645d;

    public h0(AudioPanelTaskBarViewRecommendV2 audioPanelTaskBarViewRecommendV2) {
        this.f211645d = audioPanelTaskBarViewRecommendV2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Bundle bundle;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ball/audio_panel/view/AudioPanelTaskBarViewRecommendV2$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = AudioPanelTaskBarViewRecommendV2.B;
        AudioPanelTaskBarViewRecommendV2 audioPanelTaskBarViewRecommendV2 = this.f211645d;
        gi1.b currentPlayInfo = audioPanelTaskBarViewRecommendV2.getCurrentPlayInfo();
        if (currentPlayInfo != null) {
            wt.z zVar = (wt.z) bv4.n0.c(wt.z.class);
            if (audioPanelTaskBarViewRecommendV2.f87599x != null) {
                Bundle bundle2 = new Bundle();
                y54 y54Var = audioPanelTaskBarViewRecommendV2.f87599x;
                bundle2.putInt("key_listen_sync_item_type", y54Var != null ? y54Var.f414940e : 0);
                bundle = bundle2;
            } else {
                bundle = null;
            }
            ((vt.b) zVar).k7(1, currentPlayInfo, 1, bundle, new f0(audioPanelTaskBarViewRecommendV2));
        } else {
            if (audioPanelTaskBarViewRecommendV2.f87599x != null) {
                ((u7) ((k8) ((i9) bv4.n0.c(i9.class))).Ka()).K(true);
                ((u7) ((k8) ((i9) bv4.n0.c(i9.class))).Ka()).M(false);
            }
            h9 h9VarKa = ((k8) ((i9) bv4.n0.c(i9.class))).Ka();
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            Bundle bundle3 = new Bundle();
            y54 y54Var2 = audioPanelTaskBarViewRecommendV2.f87599x;
            bundle3.putInt("key_listen_sync_item_type", y54Var2 != null ? y54Var2.f414940e : 0);
            ((u7) h9VarKa).y(context, bundle3, vc0.TingScene_MediaControlCenter, new x74.e(null, 0, 5, false, null, null, 0, 0, false, false, null, 1, null, null, null, null, false, false, null, null, false, null, false, 8386555, null), new g0(audioPanelTaskBarViewRecommendV2));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/ball/audio_panel/view/AudioPanelTaskBarViewRecommendV2$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
