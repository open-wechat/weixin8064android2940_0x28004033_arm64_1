package tf3;

import android.widget.CheckBox;
import nt0.d1;

/* loaded from: classes7.dex */
public class h extends lo.c {

    /* renamed from: d */
    public final /* synthetic */ o f364268d;

    public h(o oVar) {
        this.f364268d = oVar;
    }

    @Override // nt0.d1
    public void a(int i16, int i17, String str, d1 d1Var) {
        o oVar = this.f364268d;
        a0 a0Var = oVar.f364278e;
        if (a0Var.f364244e.getSource() == 18) {
            a0Var.f364245f = 9;
            CheckBox checkBox = oVar.f364277d;
            if (checkBox == null || !checkBox.isChecked()) {
                return;
            }
            a0Var.i();
        }
    }
}
