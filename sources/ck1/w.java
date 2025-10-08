package ck1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.brandservice.ui.BrandServiceIndexUI;
import sb0.e3;
import tw4.g4;
import tw4.o4;

/* loaded from: classes4.dex */
public class w implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BrandServiceIndexUI f24567d;

    public w(BrandServiceIndexUI brandServiceIndexUI) {
        this.f24567d = brandServiceIndexUI;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        ((e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
        boolean zL = mh4.l2.l();
        BrandServiceIndexUI brandServiceIndexUI = this.f24567d;
        if (!zL) {
            int i16 = brandServiceIndexUI.f88561g;
            if (i16 == 251658241 || i16 == 0) {
                g4Var.f(1, brandServiceIndexUI.getContext().getResources().getString(R.string.ami));
            } else if (i16 == 1) {
                g4Var.f(1, brandServiceIndexUI.getContext().getResources().getString(R.string.n56));
            }
        }
        g4Var.f(2, brandServiceIndexUI.getContext().getResources().getString(R.string.amj));
        if (((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).m()) {
            return;
        }
        g4Var.f(3, brandServiceIndexUI.getContext().getResources().getString(R.string.amk));
    }
}
