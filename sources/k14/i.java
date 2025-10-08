package k14;

import android.view.View;
import com.tencent.mm.plugin.soter.ui.SoterTestUI;
import gd5.r;
import java.util.ArrayList;

/* loaded from: classes15.dex */
public class i implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SoterTestUI f285611d;

    public i(SoterTestUI soterTestUI) {
        this.f285611d = soterTestUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/soter/ui/SoterTestUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        r rVarC = dd5.a.c();
        SoterTestUI soterTestUI = this.f285611d;
        if (rVarC == null) {
            soterTestUI.f161878p.setText("not passed: no certificate");
            ie0.a.h(this, "com/tencent/mm/plugin/soter/ui/SoterTestUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        soterTestUI.f161878p.setText("model available: " + rVarC.toString());
        ie0.a.h(this, "com/tencent/mm/plugin/soter/ui/SoterTestUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
