package oz2;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.label.ui.ContactLabelManagerUI;
import com.tencent.mm.ui.vj;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class e2 implements tz2.a {

    /* renamed from: a */
    public boolean f323299a = false;

    /* renamed from: b */
    public final /* synthetic */ ContactLabelManagerUI f323300b;

    public e2(ContactLabelManagerUI contactLabelManagerUI) {
        this.f323300b = contactLabelManagerUI;
    }

    @Override // tz2.a
    public void a() {
        tz2.v vVar = this.f323300b.B;
        if (vVar.f368299q != vVar.f368298p) {
            vVar.f368297o++;
        }
        vVar.f368299q = -1;
        vVar.f368298p = -1;
        this.f323299a = false;
    }

    @Override // tz2.a
    public void b(int i16) {
    }

    @Override // tz2.a
    public void onItemSelected(int i16) {
        this.f323300b.B.f368299q = i16;
        if (!this.f323299a) {
            vj.a();
        }
        this.f323299a = true;
    }

    @Override // tz2.a
    public boolean onMove(int i16, int i17) throws Resources.NotFoundException {
        ContactLabelManagerUI contactLabelManagerUI = this.f323300b;
        tz2.v vVar = contactLabelManagerUI.B;
        vVar.f368298p = i17;
        boolean z16 = false;
        if (i17 == 0) {
            return false;
        }
        ArrayList arrayList = vVar.f368290e;
        if (arrayList != null) {
            z16 = true;
            if (!vVar.f368289d) {
                if (!contactLabelManagerUI.f134763J) {
                    contactLabelManagerUI.f134763J = true;
                    String string = contactLabelManagerUI.getResources().getString(R.string.g9y);
                    d2 d2Var = new d2(this);
                    com.tencent.mm.ui.widget.dialog.g0 g0Var = contactLabelManagerUI.T;
                    if (g0Var == null || !g0Var.isShowing()) {
                        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(contactLabelManagerUI);
                        r1Var.g(string);
                        r1Var.m(R.string.vi);
                        r1Var.l(new f2(contactLabelManagerUI, d2Var));
                        contactLabelManagerUI.T = r1Var.f198589c;
                        r1Var.o();
                    }
                }
                return true;
            }
            Collections.swap(arrayList, i16, i17);
            contactLabelManagerUI.B.notifyItemMoved(i16, i17);
        }
        return z16;
    }
}
