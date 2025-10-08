package wk2;

import android.content.Context;
import android.view.MenuItem;
import tw4.u7;
import wq4.n15;

/* loaded from: classes3.dex */
public final class z2 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qd2.m0 f393157d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b4 f393158e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ tb2.e f393159f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.live.plugin.i f393160g;

    public z2(qd2.m0 m0Var, b4 b4Var, tb2.e eVar, com.tencent.mm.plugin.finder.live.plugin.i iVar) {
        this.f393157d = m0Var;
        this.f393158e = b4Var;
        this.f393159f = eVar;
        this.f393160g = iVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        String string;
        if (i16 == 0) {
            qd2.m0 m0Var = this.f393157d;
            int i17 = m0Var.i();
            tb2.e eVar = this.f393159f;
            b4 b4Var = this.f393158e;
            if (i17 == 1) {
                int i18 = b4.f392800q1;
                b4Var.O(m0Var);
                kotlinx.coroutines.x0 x0Var = b4Var.f20430d;
                if (x0Var != null) {
                    kotlinx.coroutines.l.d(x0Var, null, null, new b1(b4Var, eVar, m0Var, null), 3, null);
                    return;
                }
                return;
            }
            if (i17 == 2) {
                b4.j(b4Var, m0Var, eVar, this.f393160g);
                return;
            }
            Context context = b4Var.itemView.getContext();
            n15 n15Var = (n15) m0Var.f335606v.getCustom(74);
            if (n15Var == null || (string = n15Var.getString(1)) == null) {
                string = "";
            }
            u7.g(context, string);
        }
    }
}
