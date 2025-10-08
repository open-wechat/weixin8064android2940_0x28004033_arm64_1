package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public final class gm extends p04.o {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ OccupyFinderUI26 f104340b;

    public gm(OccupyFinderUI26 occupyFinderUI26) {
        this.f104340b = occupyFinderUI26;
    }

    @Override // p04.o
    public List c() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new p04.q(2, 0, R.string.jbz, R.string.f48985jc1));
        arrayList.add(new p04.q(2, 1, R.string.jbt, R.string.jbk));
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new p04.q(3, 0, R.string.jbz, R.string.ltp));
        arrayList2.add(new p04.q(3, 1, R.string.jbt, R.string.f46357tj));
        arrayList2.add(new p04.q(3, 2, R.string.ltf, R.string.ltg));
        ArrayList arrayList3 = new ArrayList();
        ph5.p0 p0Var = ph5.p0.f327427d;
        arrayList3.add(new p04.r(0, R.string.ltj, R.string.ltm, p0Var, null, null, 48, null));
        arrayList3.add(new p04.r(2, R.string.jbj, R.string.jbk, arrayList, null, null, 48, null));
        arrayList3.add(new p04.r(3, R.string.lth, R.string.lti, arrayList2, null, null, 48, null));
        ((dz0.a7) ((m00.k0) bv4.n0.c(m00.k0.class))).getClass();
        if (((Number) ((o32.g) ((oh5.n) a20.f119203r9).getValue()).p()).intValue() == 1) {
            arrayList3.add(new p04.r(6, R.string.mhs, R.string.mht, p0Var, null, null, 48, null));
        }
        arrayList3.add(new p04.r(1, R.string.ltk, R.string.ltl, p0Var, null, null, 48, null));
        return arrayList3;
    }

    @Override // p04.o
    public boolean p(int i16, int i17) {
        if (i17 == 3) {
            lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
            oh5.l[] lVarArr = new oh5.l[5];
            lVarArr[0] = new oh5.l("view_id", "public_but_not_recommended");
            OccupyFinderUI26 occupyFinderUI26 = this.f104340b;
            lVarArr[1] = new oh5.l("comment_scene", Integer.valueOf(occupyFinderUI26.getIntent().getIntExtra("key_to_comment_scene", 0)));
            lVarArr[2] = new oh5.l("finder_tab_context_id", occupyFinderUI26.getIntent().getStringExtra("key_click_tab_context_id"));
            lVarArr[3] = new oh5.l("finder_context_id", occupyFinderUI26.getIntent().getStringExtra("key_context_id"));
            int i18 = OccupyFinderUI26.F;
            lVarArr[4] = new oh5.l("click_expand_type", Integer.valueOf(occupyFinderUI26.f160809f.isGroupExpanded(occupyFinderUI26.f160819s.i(3)) ? 2 : 1));
            ((kq1.a) vVar).lc("view_clk", ph5.c1.j(lVarArr), 25496);
        }
        super.p(i16, i17);
        return true;
    }
}
