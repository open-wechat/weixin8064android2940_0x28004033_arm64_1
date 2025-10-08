package k14;

import android.view.View;
import com.tencent.mm.plugin.soter.ui.SoterTestUI;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.util.ArrayList;

/* loaded from: classes15.dex */
public class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SoterTestUI f285613d;

    public k(SoterTestUI soterTestUI) {
        this.f285613d = soterTestUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/soter/ui/SoterTestUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f285613d.f161878p.setText(dd5.a.s("sample_auth_key_name", false).a() ? StateEvent.ActionValue.STAGE_PASS : "not passed");
        ie0.a.h(this, "com/tencent/mm/plugin/soter/ui/SoterTestUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
