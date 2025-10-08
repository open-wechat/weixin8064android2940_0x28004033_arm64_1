package tf3;

import android.content.res.Resources;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.storage.d3;
import tw4.g4;
import tw4.o4;
import tw4.t4;

/* loaded from: classes7.dex */
public class z implements t4, o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f364287d;

    public z(a0 a0Var, o oVar) {
        this.f364287d = a0Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        d3 d3Var = this.f364287d.f364244e;
        if (d3Var != null && d3.g4(d3Var.h1())) {
            g4Var.a(10, R.string.bhb);
        }
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws Resources.NotFoundException {
        a0 a0Var = this.f364287d;
        d3 d3Var = a0Var.f364244e;
        if (d3Var != null && d3.g4(d3Var.h1())) {
            a0Var.j(menuItem.getItemId());
        }
    }
}
