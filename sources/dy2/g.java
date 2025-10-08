package dy2;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.i1;
import wq4.p96;
import wq4.tg5;

/* loaded from: classes4.dex */
public class g implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMActivity f217013d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ tg5 f217014e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f217015f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p96 f217016g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f217017h;

    public g(MMActivity mMActivity, tg5 tg5Var, String str, p96 p96Var, int i16) {
        this.f217013d = mMActivity;
        this.f217014e = tg5Var;
        this.f217015f = str;
        this.f217016g = p96Var;
        this.f217017h = i16;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        i1 i1Var = new i1((Context) this.f217013d, 1, false);
        i1Var.f198461i = new e(this);
        i1Var.f198469q = new f(this);
        i1Var.u();
        return false;
    }
}
