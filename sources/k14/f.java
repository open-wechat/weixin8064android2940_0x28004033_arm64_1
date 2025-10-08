package k14;

import android.view.View;
import com.tencent.mm.plugin.soter.ui.SoterTestUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class f implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SoterTestUI f285608d;

    public f(SoterTestUI soterTestUI) {
        this.f285608d = soterTestUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/soter/ui/SoterTestUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f285608d.f161878p.setText(jd5.b.c() ? "passed" : "not support");
        ie0.a.h(this, "com/tencent/mm/plugin/soter/ui/SoterTestUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
