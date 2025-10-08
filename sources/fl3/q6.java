package fl3;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerX2CDemoUI;
import java.util.ArrayList;
import nt0.kc;

/* loaded from: classes.dex */
public final class q6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerX2CDemoUI f231465d;

    public q6(RepairerX2CDemoUI repairerX2CDemoUI) {
        this.f231465d = repairerX2CDemoUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/RepairerX2CDemoUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        long jC = kc.c();
        LayoutInflater.from(this.f231465d.getContext()).inflate(R.layout.cfs, (ViewGroup) null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Repairer.RepairerX2CDemoUI", "normal x2c resource cost: " + (kc.c() - jC), null);
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/RepairerX2CDemoUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
