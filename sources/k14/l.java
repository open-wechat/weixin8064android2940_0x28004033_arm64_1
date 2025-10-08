package k14;

import android.view.View;
import com.tencent.mm.plugin.soter.ui.SoterTestUI;
import gd5.r;
import java.util.ArrayList;

/* loaded from: classes15.dex */
public class l implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SoterTestUI f285614d;

    public l(SoterTestUI soterTestUI) {
        this.f285614d = soterTestUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/soter/ui/SoterTestUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        r rVarE = dd5.a.e("sample_auth_key_name");
        SoterTestUI soterTestUI = this.f285614d;
        if (rVarE == null) {
            soterTestUI.f161878p.setText("not passed: no certificate");
            ie0.a.h(this, "com/tencent/mm/plugin/soter/ui/SoterTestUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        soterTestUI.f161878p.setText("model available: " + rVarE.toString());
        ie0.a.h(this, "com/tencent/mm/plugin/soter/ui/SoterTestUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
