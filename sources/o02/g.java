package o02;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.plugin.fav.offline.ui.FavOfflineWebViewUI;
import com.tencent.mm.ui.widget.dialog.i1;

/* loaded from: classes9.dex */
public class g implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavOfflineWebViewUI f315861d;

    public g(FavOfflineWebViewUI favOfflineWebViewUI) {
        this.f315861d = favOfflineWebViewUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        i1 i1Var = new i1((Context) this.f315861d.getContext(), 0, false);
        i1Var.f198461i = new c(this);
        i1Var.f198463m = new d(this);
        i1Var.f198469q = new e(this);
        i1Var.f198475t = new f(this);
        i1Var.u();
        return true;
    }
}
