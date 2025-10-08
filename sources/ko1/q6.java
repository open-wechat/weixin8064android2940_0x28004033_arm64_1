package ko1;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.clean.ui.fileindexui.StorageDisableAlertUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class q6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StorageDisableAlertUI f292399d;

    public q6(StorageDisableAlertUI storageDisableAlertUI) {
        this.f292399d = storageDisableAlertUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/StorageDisableAlertUI$showDialogView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.StorageDisableAlertUI", "Go to Storage Setting", null);
        String strM0 = x8.m0(com.tencent.mm.sdk.platformtools.a3.f181960a);
        ql3.f fVar = ql3.f.INSTANCE;
        StorageDisableAlertUI storageDisableAlertUI = this.f292399d;
        fVar.c(25984, 202, storageDisableAlertUI.f90403g, strM0, "", Double.valueOf(storageDisableAlertUI.f90401e));
        storageDisableAlertUI.getClass();
        try {
            Intent intent = new Intent();
            intent.setAction("android.settings.INTERNAL_STORAGE_SETTINGS");
            intent.addFlags(268435456);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(storageDisableAlertUI, arrayList2.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/StorageDisableAlertUI", "openStorageSettings", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            storageDisableAlertUI.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(storageDisableAlertUI, "com/tencent/mm/plugin/clean/ui/fileindexui/StorageDisableAlertUI", "openStorageSettings", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } catch (ActivityNotFoundException unused) {
        }
        ie0.a.h(this, "com/tencent/mm/plugin/clean/ui/fileindexui/StorageDisableAlertUI$showDialogView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
