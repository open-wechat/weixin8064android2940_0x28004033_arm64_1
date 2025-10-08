package qw4;

import android.view.MenuItem;
import com.tencent.mm.R;
import tw4.g4;

/* loaded from: classes8.dex */
public class v extends t {

    /* renamed from: b */
    public final /* synthetic */ z f340769b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(z zVar) {
        super(zVar);
        this.f340769b = zVar;
    }

    @Override // qw4.y
    public void onCreateMMMenu(g4 g4Var) {
        z zVar = this.f340769b;
        g4Var.f(3, zVar.f340773b.getString(R.string.qq));
        g4Var.f(8, zVar.f340773b.getString(R.string.qm));
        g4Var.f(7, z.b(zVar));
    }

    @Override // qw4.t, qw4.y
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        super.onMMMenuItemSelected(menuItem, i16);
    }
}
