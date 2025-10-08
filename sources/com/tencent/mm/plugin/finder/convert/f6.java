package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import wq4.al2;

/* loaded from: classes2.dex */
public final class f6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c75.s0 f97750d;

    /* renamed from: e */
    public final /* synthetic */ sf2.y0 f97751e;

    /* renamed from: f */
    public final /* synthetic */ a7 f97752f;

    public f6(c75.s0 s0Var, sf2.y0 y0Var, a7 a7Var) {
        this.f97750d = s0Var;
        this.f97751e = y0Var;
        this.f97752f = a7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z16;
        String string;
        String string2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedCommentLevel2Convert$initSelectStar$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - q52.i.f333220a >= 500) {
            z16 = false;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderFastClickHandler", "[isFastClick] true, currentClickTime:" + jCurrentTimeMillis + ", lastClickTime:" + q52.i.f333220a, null);
            z16 = true;
        }
        q52.i.f333220a = jCurrentTimeMillis;
        if (z16) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentLevel2Convert$initSelectStar$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        c75.s0 s0Var = this.f97750d;
        View viewN = s0Var.n(R.id.tu0);
        if (viewN != null) {
            j42.a1.d(viewN);
        }
        sf2.y0 y0Var = this.f97751e;
        boolean z17 = (y0Var.f355659d.D0().getExtFlag() & 2) != 0;
        int i16 = z17 ? 4 : 3;
        a7 a7Var = this.f97752f;
        a7Var.f97350e.H(y0Var, i16, new e6(y0Var, i16, a7Var));
        Context context = s0Var.f20431e;
        if (z17) {
            int i17 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
            b4Var.d(R.string.nfp);
            b4Var.b(R.raw.check_mark_regular);
            b4Var.c();
        } else {
            int i18 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var2 = new com.tencent.mm.ui.widget.dialog.b4(context);
            b4Var2.d(R.string.nfm);
            b4Var2.b(R.raw.check_mark_regular);
            b4Var2.c();
        }
        boolean z18 = !z17;
        sf2.g0.f(y0Var, z18);
        View viewN2 = s0Var.n(R.id.tu0);
        kotlin.jvm.internal.o.f(viewN2, "getView(...)");
        a7Var.D(z18, (WeImageView) viewN2);
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[6];
        lVarArr[0] = new oh5.l("feed_id", ah0.v.t(a7Var.f97351f.getItemId()));
        lVarArr[1] = new oh5.l("comment_id", ah0.v.t(y0Var.getItemId()));
        String str = "";
        if (al2VarJ3 == null || (string = al2VarJ3.getString(1)) == null) {
            string = "";
        }
        lVarArr[2] = new oh5.l("finder_context_id", string);
        if (al2VarJ3 != null && (string2 = al2VarJ3.getString(2)) != null) {
            str = string2;
        }
        lVarArr[3] = new oh5.l("finder_tab_context_id", str);
        lVarArr[4] = new oh5.l("comment_scene", al2VarJ3 != null ? Integer.valueOf(al2VarJ3.getInteger(5)) : null);
        lVarArr[5] = new oh5.l("fav_result", Integer.valueOf(i16 != 3 ? 2 : 1));
        ((kq1.a) vVar).gc("finder_comment_fav_button", "view_clk", ph5.c1.j(lVarArr), 1, false);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentLevel2Convert$initSelectStar$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
