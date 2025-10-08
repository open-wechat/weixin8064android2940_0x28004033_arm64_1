package r74;

import android.app.Activity;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.d4;
import f74.u4;
import gf5.d10;
import gf5.fz;
import gf5.kb0;
import nt0.w1;
import wq4.al0;
import wq4.bm0;
import wq4.rh4;
import wq4.tl0;
import wq4.zk0;

/* loaded from: classes9.dex */
public final class r implements qa0.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kb0 f342996a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Activity f342997b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v f342998c;

    public r(kb0 kb0Var, Activity activity, v vVar) {
        this.f342996a = kb0Var;
        this.f342997b = activity;
        this.f342998c = vVar;
    }

    @Override // qa0.u
    public void a(boolean z16, String str) {
        String listenId;
        d10 d10VarJ;
        kb0 kb0Var = this.f342996a;
        String strD = u4.d(kb0Var);
        rh4 rh4VarE = this.f342998c.e(kb0Var);
        bm0 bm0Var = new bm0();
        bm0Var.e(w1.s());
        bm0Var.j(w1.s());
        bm0Var.g(36);
        boolean z17 = x8.f182599a;
        bm0Var.c(System.currentTimeMillis());
        bm0Var.b(u4.a(kb0Var));
        fz fzVarD = kb0Var.d();
        if (fzVarD == null || (listenId = fzVarD.getListenId()) == null) {
            listenId = "";
        }
        bm0Var.i(listenId);
        zk0 zk0Var = new zk0();
        zk0Var.L0(u4.m(kb0Var));
        zk0Var.M0(u4.m(kb0Var));
        zk0Var.N0(u4.n(kb0Var));
        zk0Var.s0(strD);
        zk0Var.A0(true);
        StringBuilder sb6 = new StringBuilder("favMusic listenId: ");
        fz fzVarD2 = kb0Var.d();
        String strG = null;
        sb6.append(fzVarD2 != null ? fzVarD2.getListenId() : null);
        sb6.append(", title:");
        fz fzVarD3 = kb0Var.d();
        sb6.append(fzVarD3 != null ? fzVarD3.getTitle() : null);
        sb6.append(", coverThumbPath: ");
        sb6.append(str);
        m2.j("MicroMsg.TingShareHelper", sb6.toString(), null);
        if (str == null || str.length() == 0) {
            zk0Var.B0(true);
        } else {
            zk0Var.W = str;
        }
        zk0Var.R0(u4.j(kb0Var));
        zk0Var.p0(u4.c(kb0Var));
        zk0Var.k0(32);
        zk0Var.G0(strD);
        fz fzVarD4 = kb0Var.d();
        if (fzVarD4 != null && (d10VarJ = fzVarD4.j()) != null) {
            strG = d10VarJ.g();
        }
        zk0Var.H0(strG);
        al0 al0Var = new al0();
        al0Var.C = rh4VarE;
        zk0Var.A1 = al0Var;
        tl0 tl0Var = new tl0();
        tl0Var.o(bm0Var);
        tl0Var.f410838f.add(zk0Var);
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        String strJ = u4.j(kb0Var);
        d4 d4Var = doFavoriteEvent.f51437g;
        d4Var.f212560d = strJ;
        d4Var.f212561e = u4.c(kb0Var);
        d4Var.f212557a = tl0Var;
        d4Var.f212559c = 32;
        d4Var.f212565i = this.f342997b;
        d4Var.f212569m = 3;
        ah0.v.V(new s(doFavoriteEvent));
    }
}
