package c52;

import ah0.v;
import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import d05.z;
import java.util.ArrayList;
import ph5.c1;
import wq4.cl4;
import wq4.dl4;

/* loaded from: classes2.dex */
public final class h implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ dl4 f19637d;

    /* renamed from: e */
    public final /* synthetic */ j f19638e;

    /* renamed from: f */
    public final /* synthetic */ i f19639f;

    public h(dl4 dl4Var, j jVar, i iVar) {
        this.f19637d = dl4Var;
        this.f19638e = jVar;
        this.f19639f = iVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/logic/FinderNoInterestedLogic$NotInterestedAdapter$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("click action, text: ");
        dl4 dl4Var = this.f19637d;
        sb6.append(dl4Var.getString(1));
        sb6.append(", subType: ");
        sb6.append(dl4Var.getInteger(0));
        sb6.append(", extra: ");
        sb6.append(dl4Var.getString(2));
        m2.j("Finder.NoInterestedLogic", sb6.toString(), null);
        oh5.l[] lVarArr = new oh5.l[6];
        ((mz.m) ((nz.r) n0.c(nz.r.class))).getClass();
        lVarArr[0] = new oh5.l("finder_context_id", fx1.b.c());
        ((mz.m) ((nz.r) n0.c(nz.r.class))).getClass();
        lVarArr[1] = new oh5.l("finder_tab_context_id", fx1.b.d());
        j jVar = this.f19638e;
        Context context = jVar.itemView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        lVarArr[2] = new oh5.l("comment_scene", jzVar != null ? Integer.valueOf(jzVar.f126830m) : null);
        lVarArr[3] = new oh5.l("click_reason", dl4Var.getString(1));
        i iVar = this.f19639f;
        lVarArr[4] = new oh5.l("feed_id", v.t(iVar.f19641e));
        lVarArr[5] = new oh5.l("if_new_plan", "1");
        ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).hc("view_clk", jVar.itemView, c1.j(lVarArr), 25496);
        di5.l lVar = iVar.f19642f;
        if (lVar != null) {
            cl4 cl4Var = new cl4();
            cl4Var.set(0, Integer.valueOf(dl4Var.getInteger(0)));
            cl4Var.set(1, dl4Var.getString(2));
            lVar.invoke(cl4Var);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/logic/FinderNoInterestedLogic$NotInterestedAdapter$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
