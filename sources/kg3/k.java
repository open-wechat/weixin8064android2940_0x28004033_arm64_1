package kg3;

import android.view.MenuItem;
import com.tencent.mm.ui.widget.dialog.r3;
import tw4.e1;
import tw4.t4;
import wq4.b5;
import wq4.d5;
import wq4.e5;
import wq4.h5;

/* loaded from: classes13.dex */
public final class k implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f289289d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f289290e;

    public k(o oVar, m mVar) {
        this.f289289d = oVar;
        this.f289290e = mVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        d5 d5Var;
        h5 h5Var;
        e5 e5Var;
        b5 b5Var;
        if (i16 == 0) {
            r3 r3VarP = e1.P(this.f289289d.f289306d, "", "", true, true, j.f289273d);
            m mVar = this.f289290e;
            f fVar = mVar.f289295d;
            int i17 = (fVar == null || (h5Var = fVar.f289229a) == null || (e5Var = h5Var.f400534i) == null || (b5Var = e5Var.f397929d) == null) ? 0 : b5Var.f395306d;
            int i18 = (fVar == null || (d5Var = fVar.f289230b) == null) ? -1 : d5Var.f397104g;
            com.tencent.mm.plugin.profile.ui.tab.m mVar2 = com.tencent.mm.plugin.profile.ui.tab.m.f145284a;
            com.tencent.mm.plugin.profile.ui.tab.m.f145285b.a(i17, i18, new com.tencent.mm.plugin.profile.ui.tab.f(new i(r3VarP, mVar, i17, i18, this.f289289d)));
        }
    }
}
