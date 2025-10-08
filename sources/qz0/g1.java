package qz0;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.account.bind.ui.BindMContactIntroUI;

/* loaded from: classes6.dex */
public class g1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f341018d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BindMContactIntroUI f341019e;

    public g1(BindMContactIntroUI bindMContactIntroUI, int i16) {
        this.f341019e = bindMContactIntroUI;
        this.f341018d = i16;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        AppCompatActivity context = this.f341019e.getContext();
        LayoutInflater.from(context);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) context, 1, false);
        tw4.g4 g4Var = new tw4.g4(context);
        new tw4.g4(context);
        e1 e1Var = new e1(this);
        f1 f1Var = new f1(this);
        g4Var.clear();
        tw4.g4 g4Var2 = new tw4.g4(context);
        e1Var.onCreateMMMenu(g4Var2);
        if (g4Var2.z()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMSubMenuHelper", "show, menu empty", null);
        } else {
            i1Var.f198461i = e1Var;
            i1Var.f198469q = f1Var;
            i1Var.f198453d = null;
            i1Var.E = null;
            i1Var.u();
        }
        return false;
    }
}
