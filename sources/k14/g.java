package k14;

import android.view.View;
import com.tencent.mm.plugin.soter.ui.SoterTestUI;
import java.util.ArrayList;

/* loaded from: classes15.dex */
public class g implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SoterTestUI f285609d;

    public g(SoterTestUI soterTestUI) {
        this.f285609d = soterTestUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        gd5.k kVarB;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/soter/ui/SoterTestUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        hd5.b bVar = dd5.a.f210295c;
        if (bVar == null) {
            gd5.h.b("Soter.SoterCore", "soter: generateAppGlobalSecureKey IMPL is null, not support soter", new Object[0]);
            kVarB = new gd5.k(2);
        } else {
            kVarB = bVar.b();
        }
        this.f285609d.f161878p.setText(kVarB.a() ? "passed" : "not support");
        ie0.a.h(this, "com/tencent/mm/plugin/soter/ui/SoterTestUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
