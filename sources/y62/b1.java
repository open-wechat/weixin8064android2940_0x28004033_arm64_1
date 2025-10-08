package y62;

import android.view.MenuItem;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes.dex */
public final class b1 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ e1 f430269d;

    public b1(e1 e1Var) {
        this.f430269d = e1Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        String str;
        int itemId = menuItem.getItemId();
        e1 e1Var = this.f430269d;
        if (itemId == 1) {
            j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
            MMActivity mMActivityA3 = e1Var.A3();
            ((i70.e) oVar).getClass();
            com.tencent.mm.pluginsdk.ui.tools.g7.c(mMActivityA3, 155001, 1, 28, 1, false, null);
            return;
        }
        if (itemId != 2) {
            return;
        }
        b32.g gVar = b32.h.f11556a;
        MMActivity mMActivityA32 = e1Var.A3();
        b32.s1 s1VarB = gVar.b(mMActivityA32 != null ? np2.c.e(mMActivityA32) : null);
        if (s1VarB == null || (str = s1VarB.field_avatarUrl) == null) {
            return;
        }
        if (!(str.length() > 0)) {
            str = null;
        }
        if (str != null) {
            e1 e1Var2 = this.f430269d;
            ld2.u.p(e1Var2, null, null, new a1(e1Var2, str, null), 3, null);
        }
    }
}
