package qz0;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.bind.ui.BindQQUI;

/* loaded from: classes6.dex */
public class f3 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ g3 f341006d;

    public f3(g3 g3Var) {
        this.f341006d = g3Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() != 0) {
            return;
        }
        BindQQUI bindQQUI = this.f341006d.f341021d;
        bindQQUI.getClass();
        rg0.j1.d().g(new rz0.e1(1));
        bindQQUI.f68833g = tw4.e1.P(bindQQUI, bindQQUI.getString(R.string.yv), bindQQUI.getString(R.string.vx), true, true, new y2(bindQQUI));
    }
}
