package gq2;

import android.view.View;
import com.tencent.mm.plugin.fingerprint.ui.SoterPayTestUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class j0 implements View.OnClickListener {
    public j0(SoterPayTestUI soterPayTestUI) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fingerprint/ui/SoterPayTestUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.SoterPayTestUI", "hy: regen and upload ask", null);
        jd5.b.d(new i0(this), false, null);
        ie0.a.h(this, "com/tencent/mm/plugin/fingerprint/ui/SoterPayTestUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
