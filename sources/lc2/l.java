package lc2;

import android.view.ViewGroup;
import bv4.n0;
import com.tencent.mm.plugin.finder.assist.z3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import kotlin.jvm.internal.o;
import nz.r;
import oh5.n;
import qb2.nc;
import rg0.j1;
import wq4.ic2;
import x52.nl;

/* loaded from: classes.dex */
public final class l extends g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(ViewGroup root) {
        super(root);
        o.g(root, "root");
    }

    @Override // lc2.g
    public void a(ic2 response) {
        o.g(response, "response");
        this.f297457e = response;
        nl nlVar = nl.f420402a;
        int iIntValue = ((Number) ((o32.g) ((n) nl.V).getValue()).p()).intValue();
        ViewGroup viewGroup = this.f297456d;
        if (iIntValue == 0) {
            m2.j("LiveRecentWatchPersonal", "Recent watch experiment is close", null);
            viewGroup.setVisibility(8);
            return;
        }
        boolean z16 = nc.A;
        m2.j("LiveRecentWatchPersonal", "checkPersonalItemShow enable_recent_watch: " + z16, null);
        if (!z16) {
            viewGroup.setVisibility(8);
            return;
        }
        if (!j1.u().d().o(y2.USERINFO_LIVE_RECENT_WATCH_SETTING_BOOLEAN_SYNC, true)) {
            viewGroup.setVisibility(8);
            return;
        }
        if (viewGroup.getVisibility() == 0) {
            return;
        }
        viewGroup.setVisibility(0);
        z3 z3Var = z3.f97244a;
        String strB = b();
        ((mz.m) ((r) n0.c(r.class))).getClass();
        z3Var.a(strB, "", fx1.b.c(), "person_page_recent_viewed", "");
    }

    @Override // lc2.g
    public int c() {
        return 8;
    }

    @Override // lc2.g
    public void d() {
        kotlinx.coroutines.l.d(us4.m.a(this.f297456d), null, null, new k(this, null), 3, null);
    }
}
