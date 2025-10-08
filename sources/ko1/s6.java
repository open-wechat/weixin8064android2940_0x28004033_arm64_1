package ko1;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.clean.ui.fileindexui.StorageDisableAlertUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class s6 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StorageDisableAlertUI f292449d;

    public s6(StorageDisableAlertUI storageDisableAlertUI) {
        this.f292449d = storageDisableAlertUI;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/StorageDisableAlertUI$showDialogView$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        Intent intent = new Intent();
        StorageDisableAlertUI storageDisableAlertUI = this.f292449d;
        intent.setClassName(storageDisableAlertUI, "com.tencent.mm.plugin.repairer.ui.RepairerMainUI");
        StorageDisableAlertUI storageDisableAlertUI2 = this.f292449d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(storageDisableAlertUI2, arrayList2.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/StorageDisableAlertUI$showDialogView$3", "onLongClick", "(Landroid/view/View;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        storageDisableAlertUI2.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(storageDisableAlertUI2, "com/tencent/mm/plugin/clean/ui/fileindexui/StorageDisableAlertUI$showDialogView$3", "onLongClick", "(Landroid/view/View;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        storageDisableAlertUI.finish();
        ie0.a.i(false, this, "com/tencent/mm/plugin/clean/ui/fileindexui/StorageDisableAlertUI$showDialogView$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return false;
    }
}
