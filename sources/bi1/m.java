package bi1;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import f74.j4;
import java.util.ArrayList;
import vj.aa;
import vj.u8;

/* loaded from: classes9.dex */
public final class m implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f16269d;

    public m(a0 a0Var) {
        this.f16269d = a0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ball/audio_panel/AudioPanelFloatBallHelper$onCoverClickListener$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a0 a0Var = this.f16269d;
        m2.j("MicroMsg.AudioPanelFloatBallHelper", "FloatBallAudioPanelView onCoverClick %s", a0Var.f16239s);
        a0Var.i2().setOnCoverClickListener(null);
        gi1.b bVar = a0Var.f16239s;
        if (bVar != null) {
            ((j4) ((u8) bv4.n0.c(u8.class))).aa(bVar, false, a0Var.C);
        }
        a0.g2(a0Var, aa.f382942e);
        ie0.a.h(this, "com/tencent/mm/plugin/ball/audio_panel/AudioPanelFloatBallHelper$onCoverClickListener$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
