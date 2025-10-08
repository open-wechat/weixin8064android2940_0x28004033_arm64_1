package f44;

import android.os.Bundle;
import android.view.View;
import b94.h3;
import b94.i3;
import bi1.j0;
import bi1.r0;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import f74.k8;
import gf5.qc0;
import gf5.u20;
import java.util.ArrayList;
import urgen.ur_0025.UR_E533;
import vj.i9;
import wt.z;

/* loaded from: classes9.dex */
public final class h implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ j f225878d;

    public h(j jVar) {
        this.f225878d = jVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/taskbar/ui/section/music/TaskBarSectionAudioPanelView$updateRedDotArea$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((r0) this.f225878d.getController()).getClass();
        qc0 qc0Var = r0.f16289h;
        u20 u20Var = qc0Var != null ? qc0Var.f243668f[1] ? qc0Var.f243666d : new u20() : null;
        StringBuilder sb6 = new StringBuilder("onRedDotAreaClick\uff0c syncItem, type:");
        sb6.append(u20Var != null ? Integer.valueOf(u20Var.f244842e) : null);
        sb6.append(", title:");
        sb6.append(u20Var != null ? u20Var.getTitle() : null);
        sb6.append(", id:");
        sb6.append(u20Var != null ? u20Var.f244850p[1] ? u20Var.f244841d : "" : null);
        m2.j("MicroMsg.AudioPanelTaskBarController", sb6.toString(), null);
        ((k8) ((i9) n0.c(i9.class))).getClass();
        int i16 = i3.f13466d;
        h3 h3Var = (h3) UR_E533.UR_1332();
        if (h3Var != null) {
            UR_E533.UR_DD55(((i3) h3Var).getCppPointer());
        }
        Integer numValueOf = u20Var != null ? Integer.valueOf(u20Var.f244842e) : null;
        boolean z16 = false;
        boolean z17 = (numValueOf != null && numValueOf.intValue() == 5) || (numValueOf != null && numValueOf.intValue() == 7);
        if (u20Var != null && u20Var.f244842e == 6) {
            z16 = true;
        }
        String str = u20Var != null ? u20Var.f244850p[9] ? u20Var.f244849o : "" : null;
        gi1.b bVarMa = ((vt.b) ((z) n0.c(z.class))).ma();
        z zVar = (z) n0.c(z.class);
        Bundle bundle = new Bundle();
        bundle.putInt("key_enter_tab", z17 ? 2 : 1);
        bundle.putString("key_red_dot_buffer", str);
        bundle.putBoolean("key_enter_my_album", z16);
        ((vt.b) zVar).k7(1, bVarMa, 7, bundle, new j0());
        ie0.a.h(this, "com/tencent/mm/plugin/taskbar/ui/section/music/TaskBarSectionAudioPanelView$updateRedDotArea$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
