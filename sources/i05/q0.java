package i05;

import com.tencent.mm.ui.contact.k4;
import com.tencent.mm.ui.contact.m4;
import com.tencent.mm.ui.contact.n4;
import com.tencent.mm.ui.contact.privacy.SelectPrivacyContactsFromRangeUI;

/* loaded from: classes7.dex */
public class q0 extends n4 {

    /* renamed from: m, reason: collision with root package name */
    public final p0 f266051m;

    public q0(SelectPrivacyContactsFromRangeUI selectPrivacyContactsFromRangeUI, k4 k4Var, p0 p0Var) {
        super(k4Var, false, 0);
        this.f266051m = p0Var;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f266051m.getCount();
    }

    @Override // com.tencent.mm.ui.contact.o4
    public com.tencent.mm.ui.contact.item.d j(int i16) {
        return this.f266051m.j(i16);
    }

    @Override // com.tencent.mm.ui.contact.n4
    public void r() {
        p0 p0Var = this.f266051m;
        if (!p0Var.f266045q.equalsIgnoreCase("")) {
            p0Var.f266045q = "";
        }
        p0Var.s();
    }

    @Override // com.tencent.mm.ui.contact.n4
    public void s(String str, int[] iArr, boolean z16) {
        h();
        p0 p0Var = this.f266051m;
        if (!p0Var.f266045q.equalsIgnoreCase(str)) {
            p0Var.f266045q = str;
        }
        p0Var.s();
        m4 m4Var = this.f194091i;
        if (m4Var != null) {
            m4Var.d4(str, getCount(), true);
        }
    }
}
