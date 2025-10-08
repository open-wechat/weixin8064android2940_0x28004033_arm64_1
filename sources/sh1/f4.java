package sh1;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.SelectPackageUI;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.StartRestoringUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class f4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b4 f356221d;

    /* renamed from: e */
    public final /* synthetic */ k4 f356222e;

    public f4(b4 b4Var, k4 k4Var) {
        this.f356221d = b4Var;
        this.f356222e = k4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws ClassNotFoundException {
        k4 k4Var;
        a4 a4Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/pkg/SelectPackageUI$PackageListAdapter$onCreateViewHolder$1$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int adapterPosition = this.f356221d.getAdapterPosition();
        int i16 = -1;
        if (adapterPosition != -1 && (a4Var = (k4Var = this.f356222e).f356290d) != null) {
            Object obj = k4Var.f356291e.get(adapterPosition);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            com.tencent.wechat.aff.affroam.g gVar = (com.tencent.wechat.aff.affroam.g) obj;
            r4 r4Var = (r4) a4Var;
            com.tencent.mm.plugin.backup.roambackup.z1.a(com.tencent.mm.plugin.backup.roambackup.z1.f87555a, com.tencent.mm.plugin.backup.roambackup.x1.H, gVar, null, null, null, null, 60, null);
            com.tencent.wechat.aff.affroam.h hVar = gVar.f202448o;
            if (hVar.f202452e <= 0) {
                i16 = R.string.mzt;
            } else if (hVar.f202451d <= 0) {
                i16 = R.string.mzn;
            } else {
                jh1.j0 j0VarD = jh1.i1.f279987a.d(gVar.f202440d);
                if ((j0VarD instanceof jh1.v0) && j0VarD.b()) {
                    i16 = R.string.n0p;
                }
            }
            SelectPackageUI selectPackageUI = r4Var.f356377a;
            if (i16 > 0) {
                int i17 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
                com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(selectPackageUI);
                b4Var.d(i16);
                b4Var.b(R.raw.icons_filled_info);
                b4Var.c();
            } else {
                Intent intent = new Intent(selectPackageUI.getContext(), (Class<?>) StartRestoringUI.class);
                intent.putExtra("packageId", gVar.f202440d);
                selectPackageUI.startActivityForResult(intent, 123);
                selectPackageUI.overridePendingTransition(R.anim.df, R.anim.q);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/SelectPackageUI$PackageListAdapter$onCreateViewHolder$1$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
