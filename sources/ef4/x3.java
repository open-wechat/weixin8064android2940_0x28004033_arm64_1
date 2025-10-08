package ef4;

import android.widget.CheckBox;
import java.util.Map;

/* loaded from: classes9.dex */
public final class x3 implements tq1.a {

    /* renamed from: a */
    public final /* synthetic */ z3 f221120a;

    public x3(z3 z3Var) {
        this.f221120a = z3Var;
    }

    @Override // tq1.a
    public final Map b(String str) {
        z3 z3Var = this.f221120a;
        ge4.i iVar = ((ge4.h) z3Var.f221134b.f237823d.get(z3Var.f221148p)).f237836c;
        oh5.l[] lVarArr = new oh5.l[2];
        lVarArr[0] = new oh5.l("buy_type", Integer.valueOf(iVar == ge4.i.f237842d ? 2 : iVar == ge4.i.f237843e ? 1 : 0));
        CheckBox checkBox = z3Var.f221145m;
        if (checkBox != null) {
            lVarArr[1] = new oh5.l("is_read_agree", checkBox.isChecked() ? "1" : "0");
            return ph5.c1.j(lVarArr);
        }
        kotlin.jvm.internal.o.o("checkbox");
        throw null;
    }
}
