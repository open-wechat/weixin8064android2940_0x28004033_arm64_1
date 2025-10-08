package g01;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.account.bind.ui.BindMContactUI;
import com.tencent.mm.plugin.account.security.ui.BindSafeDeviceUI;
import com.tencent.mm.ui.MMWizardActivity;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BindSafeDeviceUI f234521d;

    public b(BindSafeDeviceUI bindSafeDeviceUI) {
        this.f234521d = bindSafeDeviceUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/security/ui/BindSafeDeviceUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("bind_scene", 1);
        BindSafeDeviceUI bindSafeDeviceUI = this.f234521d;
        intent.setClass(bindSafeDeviceUI, BindMContactUI.class);
        MMWizardActivity.O6(bindSafeDeviceUI, intent);
        ie0.a.h(this, "com/tencent/mm/plugin/account/security/ui/BindSafeDeviceUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
