package t32;

import com.tencent.mm.app.l2;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.storage.y2;
import nt0.kc;

/* loaded from: classes7.dex */
public final class w0 implements l2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r1 f360530d;

    public w0(r1 r1Var) {
        this.f360530d = r1Var;
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        r1 r1Var = this.f360530d;
        r1Var.f360507f.removeCallbacks(r1Var.f360508g);
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        r1 r1Var = this.f360530d;
        if (!r1Var.f360506e.isEmpty()) {
            a20 a20Var = a20.f118939a;
            r1Var.c(((Number) ((o32.g) ((oh5.n) a20.f119199r5).getValue()).p()).intValue(), c1.f360404e);
        }
        if (kc.c() - rg0.j1.u().d().t(y2.USERINFO_FINDER_APP_PUSH_REPORT_ENABLE_TIME_LONG, 0L) >= 86400000) {
            ah0.v.J(null, new v0(r1Var));
        }
    }
}
