package sh1;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.SelectContactUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class p3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectContactUI f356353d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ph1.u f356354e;

    public p3(SelectContactUI selectContactUI, ph1.u uVar) {
        this.f356353d = selectContactUI;
        this.f356354e = uVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/pkg/SelectContactUI$setupView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.backup.roambackup.z1 z1Var = com.tencent.mm.plugin.backup.roambackup.z1.f87555a;
        SelectContactUI selectContactUI = this.f356353d;
        com.tencent.mm.plugin.backup.roambackup.z1.b(z1Var, selectContactUI.f87445x, 5L, null, 4, null);
        Intent intent = new Intent();
        intent.putExtra("Select_Contact", (String[]) this.f356354e.getSelectedList().toArray(new String[0]));
        selectContactUI.setResult(-1, intent);
        selectContactUI.L6();
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/SelectContactUI$setupView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
