package ko1;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanNewUI;
import com.tencent.mm.plugin.clean.ui.fileindexui.StorageDisableAlertUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class r6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StorageDisableAlertUI f292426d;

    public r6(StorageDisableAlertUI storageDisableAlertUI) {
        this.f292426d = storageDisableAlertUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/StorageDisableAlertUI$showDialogView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.StorageDisableAlertUI", "Go to CleanNewUI", null);
        String strM0 = x8.m0(com.tencent.mm.sdk.platformtools.a3.f181960a);
        ql3.f fVar = ql3.f.INSTANCE;
        StorageDisableAlertUI storageDisableAlertUI = this.f292426d;
        fVar.c(25984, 203, storageDisableAlertUI.f90403g, strM0, "", Double.valueOf(storageDisableAlertUI.f90401e));
        Intent intentPutExtra = new Intent(storageDisableAlertUI, (Class<?>) CleanNewUI.class).putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2);
        kotlin.jvm.internal.o.f(intentPutExtra, "putExtra(...)");
        StorageDisableAlertUI storageDisableAlertUI2 = this.f292426d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intentPutExtra);
        Collections.reverse(arrayList2);
        ie0.a.d(storageDisableAlertUI2, arrayList2.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/StorageDisableAlertUI$showDialogView$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        storageDisableAlertUI2.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(storageDisableAlertUI2, "com/tencent/mm/plugin/clean/ui/fileindexui/StorageDisableAlertUI$showDialogView$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        storageDisableAlertUI.overridePendingTransition(0, 0);
        ie0.a.h(this, "com/tencent/mm/plugin/clean/ui/fileindexui/StorageDisableAlertUI$showDialogView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
