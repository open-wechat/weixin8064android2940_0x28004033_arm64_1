package lf1;

import ah0.v;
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
import qa0.u;
import wq4.al0;
import wq4.bm0;
import wq4.rh4;
import wq4.tl0;
import wq4.zk0;

/* loaded from: classes9.dex */
public final class e implements u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kb0 f298031a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Activity f298032b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f298033c;

    public e(kb0 kb0Var, Activity activity, h hVar) {
        this.f298031a = kb0Var;
        this.f298032b = activity;
        this.f298033c = hVar;
    }

    @Override // qa0.u
    public void a(boolean z16, String str) {
        d10 d10VarJ;
        kb0 kb0Var = this.f298031a;
        String strD = u4.d(kb0Var);
        rh4 rh4VarC = this.f298033c.c(kb0Var);
        bm0 bm0Var = new bm0();
        bm0Var.e(w1.s());
        bm0Var.j(w1.s());
        bm0Var.g(36);
        boolean z17 = x8.f182599a;
        bm0Var.c(System.currentTimeMillis());
        bm0Var.b(u4.a(kb0Var));
        zk0 zk0Var = new zk0();
        zk0Var.L0(u4.m(kb0Var));
        zk0Var.M0(u4.m(kb0Var));
        zk0Var.N0(u4.n(kb0Var));
        zk0Var.s0(strD);
        zk0Var.A0(true);
        StringBuilder sb6 = new StringBuilder("favMusic listenId: ");
        fz fzVarD = kb0Var.d();
        String strG = null;
        sb6.append(fzVarD != null ? fzVarD.getListenId() : null);
        sb6.append(", title:");
        fz fzVarD2 = kb0Var.d();
        sb6.append(fzVarD2 != null ? fzVarD2.getTitle() : null);
        sb6.append(", coverThumbPath: ");
        sb6.append(str);
        m2.j("MicroMsg.BizAudioShareHelper", sb6.toString(), null);
        if (str == null || str.length() == 0) {
            zk0Var.B0(true);
        } else {
            zk0Var.W = str;
        }
        zk0Var.R0(u4.j(kb0Var));
        zk0Var.p0(u4.c(kb0Var));
        zk0Var.k0(32);
        zk0Var.G0(strD);
        fz fzVarD3 = kb0Var.d();
        if (fzVarD3 != null && (d10VarJ = fzVarD3.j()) != null) {
            strG = d10VarJ.g();
        }
        zk0Var.H0(strG);
        al0 al0Var = new al0();
        al0Var.C = rh4VarC;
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
        d4Var.f212565i = this.f298032b;
        d4Var.f212569m = 3;
        v.V(new f(doFavoriteEvent));
    }
}
