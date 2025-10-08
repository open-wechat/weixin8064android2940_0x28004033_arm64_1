package com.tencent.mm.plugin.finder.ui;

import android.graphics.Color;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import wq4.al2;

/* loaded from: classes.dex */
public final class i0 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderAggregationSettingUI f121657d;

    public i0(FinderAggregationSettingUI finderAggregationSettingUI) {
        this.f121657d = finderAggregationSettingUI;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        if (g4Var.z()) {
            int color = Color.parseColor("#FA5151");
            FinderAggregationSettingUI context = this.f121657d;
            g4Var.d(0, color, context.getContext().getResources().getString(R.string.mai));
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar = (jz) d05.z.f207384a.a(context).a(jz.class);
            al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
            lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
            oh5.l[] lVarArr = new oh5.l[4];
            lVarArr[0] = new oh5.l("expose_type", 0);
            lVarArr[1] = new oh5.l("finder_context_id", al2VarJ3 != null ? al2VarJ3.getString(1) : null);
            lVarArr[2] = new oh5.l("finder_tab_context_id", al2VarJ3 != null ? al2VarJ3.getString(2) : null);
            lVarArr[3] = new oh5.l("comment_scene", al2VarJ3 != null ? Integer.valueOf(al2VarJ3.getInteger(5)) : null);
            ((kq1.a) vVar).gc("recently_browse_feed_delete", "view_exp", ph5.c1.j(lVarArr), 1, false);
        }
    }
}
