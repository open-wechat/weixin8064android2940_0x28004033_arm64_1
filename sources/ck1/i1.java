package ck1;

import android.content.res.Resources;
import android.view.MenuItem;
import com.tencent.mm.ui.tools.q5;

/* loaded from: classes7.dex */
public class i1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ j1 f24482d;

    public i1(j1 j1Var) {
        this.f24482d = j1Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) throws Resources.NotFoundException {
        j1 j1Var = this.f24482d;
        q5 q5Var = j1Var.f24488c;
        if (q5Var != null) {
            q5Var.a();
            j1Var.f24488c = null;
        }
        j1Var.f24488c = new q5(j1Var.f24486a);
        q5 q5Var2 = j1Var.f24488c;
        q5Var2.f197367u = new g1(this);
        q5Var2.f197368v = new h1(this);
        q5Var2.d();
        return false;
    }
}
