package t65;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import mh4.l2;
import sb0.e3;
import tw4.g4;
import tw4.o4;

/* loaded from: classes3.dex */
public final class c0 implements o4 {

    /* renamed from: d */
    public final /* synthetic */ boolean f361823d;

    /* renamed from: e */
    public final /* synthetic */ f0 f361824e;

    public c0(boolean z16, f0 f0Var) {
        this.f361823d = z16;
        this.f361824e = f0Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        g4Var.clear();
        boolean z16 = this.f361823d;
        boolean z17 = false;
        f0 f0Var = this.f361824e;
        if (z16) {
            g4Var.h(0, f0Var.getString(R.string.i29), R.raw.icons_filled_share, f0Var.getColor(R.color.m));
        }
        g4Var.h(2, f0Var.getString(R.string.hjg), R.raw.bottomsheet_icon_fav, 0);
        if (yo.p.f438033b != null) {
            ((mh4.t0) bv4.n0.c(mh4.t0.class)).getClass();
            ((e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
            z17 = !l2.l();
            m2.j("MicroMsg.ImageQueryComposeOp", "getWebSearchIsToShow: " + z17, null);
        }
        if (z17) {
            g4Var.h(9, f0Var.getString(R.string.fz9), R.raw.icons_filled_search_logo, f0Var.getColor(R.color.ac));
        }
    }
}
