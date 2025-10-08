package tl2;

import bv4.n0;
import com.tencent.mm.plugin.finder.ui.fragment.FinderLbsSameCityTabFragment;
import iw1.f0;
import java.util.Map;
import ph5.c1;

/* loaded from: classes2.dex */
public final class s implements tq1.a {

    /* renamed from: a */
    public final /* synthetic */ FinderLbsSameCityTabFragment f365468a;

    public s(FinderLbsSameCityTabFragment finderLbsSameCityTabFragment) {
        this.f365468a = finderLbsSameCityTabFragment;
    }

    @Override // tq1.a
    public final Map b(String str) {
        oh5.l[] lVarArr = new oh5.l[7];
        String strYa = ((by1.g) ((f0) n0.c(f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        lVarArr[0] = new oh5.l("behaviour_session_id", strYa);
        ((mz.m) ((nz.r) n0.c(nz.r.class))).getClass();
        String strC = fx1.b.c();
        if (strC == null) {
            strC = "";
        }
        lVarArr[1] = new oh5.l("finder_context_id", strC);
        ((mz.m) ((nz.r) n0.c(nz.r.class))).getClass();
        String strD = fx1.b.d();
        if (strD == null) {
            strD = "";
        }
        lVarArr[2] = new oh5.l("finder_tab_context_id", strD);
        FinderLbsSameCityTabFragment finderLbsSameCityTabFragment = this.f365468a;
        finderLbsSameCityTabFragment.getClass();
        lVarArr[3] = new oh5.l("comment_scene", Integer.valueOf(com.tencent.mm.plugin.appbrand.jsapi.nfc.t.CTRL_INDEX));
        lVarArr[4] = new oh5.l("extra_info", "");
        lVarArr[5] = new oh5.l("enter_source_info", "");
        lVarArr[6] = new oh5.l("tab_enter_type", Integer.valueOf(finderLbsSameCityTabFragment.f121585u.f365466d));
        return c1.j(lVarArr);
    }
}
