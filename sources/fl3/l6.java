package fl3;

import android.view.View;
import android.widget.Toast;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerTextStatusShowConfigUI;
import com.tencent.mm.sdk.platformtools.v9;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class l6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RepairerTextStatusShowConfigUI f231418d;

    public l6(RepairerTextStatusShowConfigUI repairerTextStatusShowConfigUI) {
        this.f231418d = repairerTextStatusShowConfigUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/RepairerTextStatusShowConfigUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ia0.z0 z0Var = (ia0.z0) ((ja0.f0) bv4.n0.c(ja0.f0.class));
        z0Var.getClass();
        if (vs4.c.a() || v9.f182561c) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Toast.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, "start insert..", 0).show();
            kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), kotlinx.coroutines.p1.f293216c, null, new ia0.y0(z0Var, jCurrentTimeMillis, null), 2, null);
        }
        Toast.makeText(this.f231418d.getContext(), "done", 0).show();
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/RepairerTextStatusShowConfigUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
