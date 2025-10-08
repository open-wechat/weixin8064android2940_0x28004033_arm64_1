package th1;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.SelectPackageUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.o3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class a1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o3 f364408d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f364409e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b1 f364410f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b2 f364411g;

    public a1(o3 o3Var, boolean z16, b1 b1Var, b2 b2Var) {
        this.f364408d = o3Var;
        this.f364409e = z16;
        this.f364410f = b1Var;
        this.f364411g = b2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/uic/RoamDeleteContactBottomUIC$showDeleteBottomSheet$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f364408d.z();
        boolean z16 = this.f364409e;
        b1 b1Var = this.f364410f;
        if (z16) {
            m2.j(d05.o.TAG, "Before deleteBackupDataAsync, delete all conversation", null);
            com.tencent.mm.plugin.backup.roambackup.q0.f87256a.d(b1Var.f364418d, new ArrayList(), true);
        } else {
            StringBuilder sb6 = new StringBuilder("Before deleteBackupDataAsync, selectedList.size=");
            b2 b2Var = this.f364411g;
            sb6.append(b2Var.f364427n.size());
            m2.j(d05.o.TAG, sb6.toString(), null);
            com.tencent.mm.plugin.backup.roambackup.q0.f87256a.d(b1Var.f364418d, new ArrayList(b2Var.f364427n), false);
        }
        Intent intent = new Intent(b1Var.getActivity(), (Class<?>) SelectPackageUI.class);
        intent.putExtra("expandCard", true);
        intent.putExtra("packageId", b1Var.f364418d);
        intent.addFlags(67108864);
        AppCompatActivity activity = b1Var.getActivity();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(activity, arrayList2.toArray(), "com/tencent/mm/plugin/backup/roambackup/uic/RoamDeleteContactBottomUIC$showDeleteBottomSheet$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(activity, "com/tencent/mm/plugin/backup/roambackup/uic/RoamDeleteContactBottomUIC$showDeleteBottomSheet$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ft4.f fVarJ3 = b1Var.J3();
        if (fVarJ3 != null) {
            fVarJ3.v(new c(null, 1, null));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/uic/RoamDeleteContactBottomUIC$showDeleteBottomSheet$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
