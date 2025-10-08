package we3;

import bv4.n0;
import com.tencent.mm.repairer.config.c2cpreload.RepairerConfigC2CPreloadInsertAsync;
import rd5.t0;
import s53.d0;
import s53.e0;

/* loaded from: classes7.dex */
public class j implements s53.z {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f391472d;

    public j(n nVar) {
        this.f391472d = nVar;
    }

    @Override // s53.z
    public void T0(e0 e0Var, d0 d0Var) {
        if (vs4.c.f385908d) {
            return;
        }
        if (((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Ta(new RepairerConfigC2CPreloadInsertAsync()) != 1) {
            n.Ca(this.f391472d, d0Var);
            return;
        }
        ((t0) t0.f344539d).h(new i(this, d0Var), "C2CPreloadThread");
    }
}
