package k14;

import android.view.View;
import com.tencent.mm.plugin.soter.ui.SoterTestUI;
import java.util.ArrayList;

/* loaded from: classes15.dex */
public class h implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SoterTestUI f285610d;

    public h(SoterTestUI soterTestUI) {
        this.f285610d = soterTestUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/soter/ui/SoterTestUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f285610d.f161878p.setText(dd5.a.r().a() ? "passed" : "not passed");
        ie0.a.h(this, "com/tencent/mm/plugin/soter/ui/SoterTestUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
