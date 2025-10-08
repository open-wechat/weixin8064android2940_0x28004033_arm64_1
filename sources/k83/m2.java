package k83;

import android.view.MenuItem;
import com.tencent.mm.plugin.multitalk.ui.MultiTalkMainUI;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.ui;
import com.tencent.mm.ui.vd;

/* loaded from: classes10.dex */
public final class m2 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g3 f287513d;

    public m2(g3 g3Var) {
        this.f287513d = g3Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        g3 g3Var = this.f287513d;
        if (itemId != 1) {
            if (itemId != 2) {
                return;
            }
            g3.a(g3Var);
        } else {
            MultiTalkMainUI multiTalkMainUI = g3Var.f287392a;
            multiTalkMainUI.f141434u = true;
            vd.f(multiTalkMainUI.getTaskId(), null);
            if (oj.t0()) {
                ui.f(g3Var.f287392a, true);
            }
        }
    }
}
