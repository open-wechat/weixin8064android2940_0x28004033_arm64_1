package sh1;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.PackageManagerUI;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.SelectPackageUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class g4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b4 f356239d;

    /* renamed from: e */
    public final /* synthetic */ k4 f356240e;

    public g4(b4 b4Var, k4 k4Var) {
        this.f356239d = b4Var;
        this.f356240e = k4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        k4 k4Var;
        a4 a4Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/pkg/SelectPackageUI$PackageListAdapter$onCreateViewHolder$1$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int adapterPosition = this.f356239d.getAdapterPosition();
        if (adapterPosition != -1 && (a4Var = (k4Var = this.f356240e).f356290d) != null) {
            Object obj = k4Var.f356291e.get(adapterPosition);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            com.tencent.wechat.aff.affroam.g gVar = (com.tencent.wechat.aff.affroam.g) obj;
            r4 r4Var = (r4) a4Var;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectPackageUI", "onManagerBtnClick, pkgId=" + gVar.f202440d, null);
            com.tencent.mm.plugin.backup.roambackup.z1.a(com.tencent.mm.plugin.backup.roambackup.z1.f87555a, com.tencent.mm.plugin.backup.roambackup.x1.I, gVar, null, null, null, null, 60, null);
            Intent intent = new Intent(r4Var.f356377a.getContext(), (Class<?>) PackageManagerUI.class);
            intent.putExtra("packageId", gVar.f202440d);
            SelectPackageUI selectPackageUI = r4Var.f356377a;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(selectPackageUI, arrayList2.toArray(), "com/tencent/mm/plugin/backup/roambackup/ui/pkg/SelectPackageUI$onCreate$3", "onManagerBtnClick", "(Lcom/tencent/wechat/aff/affroam/AffRoamBackupPackage;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            selectPackageUI.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(selectPackageUI, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/SelectPackageUI$onCreate$3", "onManagerBtnClick", "(Lcom/tencent/wechat/aff/affroam/AffRoamBackupPackage;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/SelectPackageUI$PackageListAdapter$onCreateViewHolder$1$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
