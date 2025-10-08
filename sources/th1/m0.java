package th1;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class m0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ n0 f364497d;

    public m0(n0 n0Var) {
        this.f364497d = n0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        b2 b2Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/uic/RoamBottomContactAvatarUIC$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n0 n0Var = this.f364497d;
        ft4.f fVarD3 = n0Var.f364504g;
        if (fVarD3 == null) {
            fVarD3 = n0Var.D3();
            n0Var.f364504g = fVarD3;
        }
        if (fVarD3 != null && (b2Var = (b2) fVarD3.getState()) != null) {
            Intent intent = new Intent();
            intent.putExtra("already_select_contact", (String[]) b2Var.f364427n.toArray(new String[0]));
            d05.j0.a(intent, c1.class);
            d05.j0.a(intent, w1.class);
            d05.j0.a(intent, t1.class);
            j15.c cVar = new j15.c();
            cVar.f276078a.f276079a = n0Var.getActivity();
            cVar.d(intent);
            cVar.c(true);
            cVar.a("com.tencent.mm.plugin.backup.roambackup.ui.pkg.RoamSelectContactUI");
            cVar.g(126);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/uic/RoamBottomContactAvatarUIC$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
