package k14;

import android.view.View;
import com.tencent.mm.plugin.soter.ui.SoterTestUI;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.util.ArrayList;

/* loaded from: classes15.dex */
public class j implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SoterTestUI f285612d;

    public j(SoterTestUI soterTestUI) {
        this.f285612d = soterTestUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        gd5.k kVarC;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/soter/ui/SoterTestUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        hd5.b bVar = dd5.a.f210295c;
        if (bVar == null) {
            gd5.h.b("Soter.SoterCore", "soter: generateAuthKey IMPL is null, not support soter", new Object[0]);
            kVarC = new gd5.k(2);
        } else {
            kVarC = bVar.c("sample_auth_key_name");
        }
        this.f285612d.f161878p.setText(kVarC.a() ? StateEvent.ActionValue.STAGE_PASS : "not passed");
        ie0.a.h(this, "com/tencent/mm/plugin/soter/ui/SoterTestUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
