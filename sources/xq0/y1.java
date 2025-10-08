package xq0;

import android.view.View;
import com.tencent.mm.mj_publisher.finder.movie_composing.music.SoundTrackPanel;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class y1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ q2 f426848d;

    public y1(q2 q2Var) {
        this.f426848d = q2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/MusicEntranceV2Plugin$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        js0.m7 m7Var = (js0.m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.a6(m7Var, null), 3, null);
        SoundTrackPanel soundTrackPanel = this.f426848d.f426654v;
        if (soundTrackPanel != null) {
            soundTrackPanel.d();
        }
        x.u(this.f426848d, false, 1, null);
        com.tencent.mm.plugin.recordvideo.ui.editor.music.component.g gVarD = this.f426848d.c().f426697a.e().d();
        if (gVarD != null) {
            gVarD.h(null, false);
        }
        if (!this.f426848d.c().f426699c) {
            ShootComposingPluginLayout shootComposingPluginLayout = (ShootComposingPluginLayout) this.f426848d.f426641f;
            kotlinx.coroutines.l.d(shootComposingPluginLayout.getScope(), null, null, new t4(shootComposingPluginLayout, null), 3, null);
            shootComposingPluginLayout.E0(false, false);
        }
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/MusicEntranceV2Plugin$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
