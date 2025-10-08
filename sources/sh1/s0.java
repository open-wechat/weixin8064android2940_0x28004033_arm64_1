package sh1;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.CheckPackageContentUI;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.SelectPackageUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class s0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f356381d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CheckPackageContentUI f356382e;

    public s0(com.tencent.mm.ui.widget.dialog.o3 o3Var, CheckPackageContentUI checkPackageContentUI) {
        this.f356381d = o3Var;
        this.f356382e = checkPackageContentUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/pkg/CheckPackageContentUI$showDeleteBottomSheet$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f356381d.z();
        CheckPackageContentUI checkPackageContentUI = this.f356382e;
        w wVar = checkPackageContentUI.f87389q;
        if (wVar == null) {
            kotlin.jvm.internal.o.o("conversationAdapter");
            throw null;
        }
        if (wVar.v()) {
            com.tencent.mm.sdk.platformtools.m2.j(checkPackageContentUI.f87381f, "Before deleteBackupDataAsync, delete all conversation", null);
            com.tencent.mm.plugin.backup.roambackup.q0.f87256a.d(checkPackageContentUI.f87382g, new ArrayList(), true);
        } else {
            ArrayList<s> arrayList2 = checkPackageContentUI.f87394v;
            ArrayList arrayList3 = new ArrayList();
            for (s sVar : arrayList2) {
                String str = sVar.f356380c ? sVar.f356378a : null;
                if (str != null) {
                    arrayList3.add(str);
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j(checkPackageContentUI.f87381f, "Before deleteBackupDataAsync, selectedList.size=" + arrayList3.size(), null);
            com.tencent.mm.plugin.backup.roambackup.q0.f87256a.d(checkPackageContentUI.f87382g, arrayList3, false);
        }
        Intent intent = new Intent(checkPackageContentUI, (Class<?>) SelectPackageUI.class);
        intent.putExtra("expandCard", true);
        intent.putExtra("packageId", checkPackageContentUI.f87382g);
        intent.addFlags(67108864);
        CheckPackageContentUI checkPackageContentUI2 = this.f356382e;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(intent);
        Collections.reverse(arrayList4);
        ie0.a.d(checkPackageContentUI2, arrayList4.toArray(), "com/tencent/mm/plugin/backup/roambackup/ui/pkg/CheckPackageContentUI$showDeleteBottomSheet$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        checkPackageContentUI2.startActivity((Intent) arrayList4.get(0));
        ie0.a.f(checkPackageContentUI2, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/CheckPackageContentUI$showDeleteBottomSheet$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        checkPackageContentUI.S6();
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/CheckPackageContentUI$showDeleteBottomSheet$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
