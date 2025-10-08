package c35;

import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.h3;
import tw4.t4;
import wq4.k80;
import wq4.l80;

/* loaded from: classes.dex */
public final class x0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f19454d;

    public x0(int i16, e1 e1Var) {
        this.f19454d = e1Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1) {
            e1 e1Var = this.f19454d;
            e1Var.getClass();
            m2.j("MicroMsg.Mvvm.SelectLabelActionBarUIC", "dealDeleteLabel() called", null);
            kz2.l.a(kz2.l.f294663a, e1Var.getIntent().getIntExtra("key_label_click_source", 0), 16, 0, 0, 0, 28, null);
            h3 h3VarG1 = kz2.r.aa().G1(e1Var.getActivity().getIntent().getStringExtra("label_id"));
            if (h3VarG1.field_isTemporary) {
                if (kz2.r.aa().delete(h3VarG1, "labelID")) {
                    e1Var.K3();
                    return;
                } else {
                    m2.s(d05.o.TAG, "cpan[doDeleteContactLabel] fail.", null);
                    e1Var.J3();
                    return;
                }
            }
            AppCompatActivity activity = e1Var.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            e1Var.f19390d = ((d35.o) d05.z.f207384a.a(activity).a(d35.o.class)).I3();
            k80 k80Var = new k80();
            k80Var.f402962d = String.valueOf(h3VarG1.field_labelID);
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            lVar.f66577d = 637;
            lVar.f66576c = "/cgi-bin/micromsg-bin/delcontactlabel";
            lVar.f66574a = k80Var;
            lVar.f66575b = new l80();
            com.tencent.mm.modelbase.o oVarA = lVar.a();
            com.tencent.mm.modelbase.i iVar = new com.tencent.mm.modelbase.i();
            iVar.k(oVarA);
            iVar.j().K(new t0(k80Var, e1Var));
        }
    }
}
