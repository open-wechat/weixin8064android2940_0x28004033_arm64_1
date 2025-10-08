package fl3;

import android.view.View;
import java.util.ArrayList;
import nt0.kc;

/* loaded from: classes.dex */
public final class o6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public static final o6 f231451d = new o6();

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/RepairerX2CDemoUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        long jC = kc.c();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Repairer.RepairerX2CDemoUI", "preload x2c resource cost: " + (kc.c() - jC), null);
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/RepairerX2CDemoUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
