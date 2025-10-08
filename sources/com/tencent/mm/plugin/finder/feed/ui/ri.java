package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.ui.FinderAggregationSettingUI;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import org.json.JSONException;
import wq4.al2;

/* loaded from: classes.dex */
public final class ri implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderSelfHistoryUI f104697d;

    public ri(FinderSelfHistoryUI finderSelfHistoryUI) {
        this.f104697d = finderSelfHistoryUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) throws JSONException, ClassNotFoundException {
        kotlin.jvm.internal.o.g(it, "it");
        Intent intent = new Intent();
        fz fzVar = jz.f126821y1;
        FinderSelfHistoryUI finderSelfHistoryUI = this.f104697d;
        AppCompatActivity context = finderSelfHistoryUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        fz.e(fzVar, context, intent, 0L, null, 0, 0, false, 0, 252, null);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).getClass();
        intent.setClass(finderSelfHistoryUI, FinderAggregationSettingUI.class);
        finderSelfHistoryUI.startActivityForResult(intent, 1);
        jz jzVarF = fzVar.f(finderSelfHistoryUI);
        al2 al2VarJ3 = jzVarF != null ? jzVarF.J3() : null;
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[3];
        lVarArr[0] = new oh5.l("finder_context_id", al2VarJ3 != null ? al2VarJ3.getString(1) : null);
        lVarArr[1] = new oh5.l("finder_tab_context_id", al2VarJ3 != null ? al2VarJ3.getString(2) : null);
        lVarArr[2] = new oh5.l("comment_scene", al2VarJ3 != null ? Integer.valueOf(al2VarJ3.getInteger(5)) : null);
        ((kq1.a) vVar).gc("recently_browse_more", "view_clk", ph5.c1.j(lVarArr), 1, false);
        return true;
    }
}
