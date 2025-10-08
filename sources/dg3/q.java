package dg3;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.newbizinfo.auth.NewBizInfoAuthMainUI;
import com.tencent.mm.ui.widget.dialog.r3;
import tw4.e1;
import tw4.t4;
import wq4.t05;

/* loaded from: classes3.dex */
public final class q implements t4 {

    /* renamed from: d */
    public final /* synthetic */ r f211189d;

    /* renamed from: e */
    public final /* synthetic */ int f211190e;

    public q(r rVar, int i16) {
        this.f211189d = rVar;
        this.f211190e = i16;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        r rVar = this.f211189d;
        z zVar = rVar.f211192e;
        Object obj = rVar.f211191d.get(this.f211190e);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        t05 t05Var = (t05) obj;
        zVar.getClass();
        r3 r3Var = zVar.f211205g;
        if (r3Var != null) {
            r3Var.dismiss();
            zVar.f211205g = null;
        }
        zVar.f211205g = e1.P(zVar.getContext(), null, zVar.getString(R.string.zq), true, true, y.f211201d);
        String str = ((NewBizInfoAuthMainUI) ((oh5.n) zVar.f211206h).getValue()).f145136f;
        if (str != null) {
            new gj4.b(3, str, "", t05Var.f410361d, 7).j().K(new x(zVar, t05Var, 7));
        } else {
            kotlin.jvm.internal.o.o("appId");
            throw null;
        }
    }
}
