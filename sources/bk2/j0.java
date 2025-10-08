package bk2;

import android.view.ViewGroup;
import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public final class j0 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f16727d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q0 f16728e;

    public j0(com.tencent.mm.ui.widget.dialog.i1 i1Var, q0 q0Var) {
        this.f16727d = i1Var;
        this.f16728e = q0Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        this.f16727d.o(null);
        g4Var.clear();
        q0 q0Var = this.f16728e;
        boolean zG3 = ((dk2.j) q0Var.P0(dk2.j.class)).G3();
        ViewGroup viewGroup = q0Var.f3734d;
        if (zG3) {
            dk2.j jVar = (dk2.j) q0Var.P0(dk2.j.class);
            int i16 = jVar.f212132u;
            if (i16 != -1 ? i16 == 5 : jVar.C3().getInteger(31) == 5) {
                g4Var.g(6, viewGroup.getContext().getResources().getString(R.string.eag), R.raw.icons_outlined_eyes_on);
            } else {
                g4Var.g(7, viewGroup.getContext().getResources().getString(R.string.eaf), R.raw.icons_outlined_eyes_off);
            }
            g4Var.g(8, viewGroup.getContext().getResources().getString(R.string.eae), R.raw.icons_outlined_delete);
        } else {
            g4Var.g(4, viewGroup.getContext().getResources().getString(R.string.f47587dy4), R.raw.icons_outlined_report_problem);
        }
        if (!((zd2.w0) q0Var.P0(zd2.w0.class)).B3() || ((dk2.j) q0Var.P0(dk2.j.class)).G3()) {
            return;
        }
        g4Var.b(9, R.string.egf, R.raw.finder_live_ticket_icon_in_live);
    }
}
