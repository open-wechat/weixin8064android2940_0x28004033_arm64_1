package sh1;

import android.view.View;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.PackageDeleteConfirmUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class k2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PackageDeleteConfirmUI f356282d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.v1 f356283e;

    public k2(PackageDeleteConfirmUI packageDeleteConfirmUI, com.tencent.mm.ui.widget.dialog.v1 v1Var) {
        this.f356282d = packageDeleteConfirmUI;
        this.f356283e = v1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/pkg/PackageDeleteConfirmUI$showDeletePackageOnlySheet$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("PackageDeleteConfirmUI", "[showDeletePackageOnlySheet] hide confirm view", null);
        this.f356282d.f87418o++;
        this.f356283e.o();
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/PackageDeleteConfirmUI$showDeletePackageOnlySheet$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
