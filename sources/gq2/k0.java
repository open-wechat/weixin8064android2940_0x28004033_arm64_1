package gq2;

import android.view.View;
import com.tencent.mm.plugin.fingerprint.ui.SoterPayTestUI;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class k0 implements View.OnClickListener {
    public k0(SoterPayTestUI soterPayTestUI) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fingerprint/ui/SoterPayTestUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/fingerprint/ui/SoterPayTestUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
