package sh1;

import android.view.View;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.PackageDeleteConfirmUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class l2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PackageDeleteConfirmUI f356299d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.v1 f356300e;

    public l2(PackageDeleteConfirmUI packageDeleteConfirmUI, com.tencent.mm.ui.widget.dialog.v1 v1Var) {
        this.f356299d = packageDeleteConfirmUI;
        this.f356300e = v1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/pkg/PackageDeleteConfirmUI$showDeletePackageOnlySheet$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("PackageDeleteConfirmUI", "[showDeletePackageOnlySheet] start delete", null);
        PackageDeleteConfirmUI.L6(this.f356299d);
        this.f356300e.o();
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/PackageDeleteConfirmUI$showDeletePackageOnlySheet$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
