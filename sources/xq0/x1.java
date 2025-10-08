package xq0;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.mj_publisher.finder.movie_composing.music.SoundTrackPanel;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class x1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ q2 f426814d;

    public x1(q2 q2Var) {
        this.f426814d = q2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/MusicEntranceV2Plugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SoundTrackPanel soundTrackPanel = this.f426814d.f426654v;
        if (!(soundTrackPanel != null && soundTrackPanel.getVisibility() == 0)) {
            q2 q2Var = this.f426814d;
            if (!q2Var.c().f426699c) {
                ShootComposingPluginLayout shootComposingPluginLayout = (ShootComposingPluginLayout) q2Var.f426641f;
                shootComposingPluginLayout.getClass();
                js0.m7 m7Var = (js0.m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
                kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.h2(m7Var, null), 3, null);
                shootComposingPluginLayout.c1(false);
                kotlinx.coroutines.l.d(shootComposingPluginLayout.getScope(), null, null, new c9(shootComposingPluginLayout, null), 3, null);
                s3 s3VarC = q2Var.c();
                if (!s3VarC.f426699c) {
                    x3 x3Var = s3VarC.f426697a;
                    if (!x3Var.isShow()) {
                        x3Var.e();
                        x3Var.setShow(true);
                    }
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/MusicEntranceV2Plugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
