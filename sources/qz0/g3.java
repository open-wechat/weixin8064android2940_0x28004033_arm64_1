package qz0;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.account.bind.ui.BindQQUI;

/* loaded from: classes6.dex */
public class g3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BindQQUI f341021d;

    public g3(BindQQUI bindQQUI) {
        this.f341021d = bindQQUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        AppCompatActivity context = this.f341021d.getContext();
        LayoutInflater.from(context);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) context, 1, false);
        tw4.g4 g4Var = new tw4.g4(context);
        new tw4.g4(context);
        e3 e3Var = new e3(this);
        f3 f3Var = new f3(this);
        g4Var.clear();
        tw4.g4 g4Var2 = new tw4.g4(context);
        e3Var.onCreateMMMenu(g4Var2);
        if (g4Var2.z()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMSubMenuHelper", "show, menu empty", null);
        } else {
            i1Var.f198461i = e3Var;
            i1Var.f198469q = f3Var;
            i1Var.f198453d = null;
            i1Var.E = null;
            i1Var.u();
        }
        return false;
    }
}
