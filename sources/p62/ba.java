package p62;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import wq4.rv1;

/* loaded from: classes.dex */
public final class ba implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ gb f324660d;

    public ba(gb gbVar) {
        this.f324660d = gbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/component/FinderLiveVisitorNoticeQRCodeUIC$initView$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        HashMap map = new HashMap();
        gb gbVar = this.f324660d;
        rv1 rv1Var = gbVar.I;
        if (rv1Var == null || (string = rv1Var.getString(4)) == null) {
            string = "";
        }
        map.put("notice_id", string);
        bv4.m mVarC = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa.j5((pp2.qa) mVarC, yc2.q1.f434305o2, map, null, "200", null, null, false, 116, null);
        gbVar.getClass();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) gbVar.getContext(), 0, true);
        i1Var.O1 = false;
        i1Var.L1 = true;
        i1Var.U1 = false;
        ((com.tencent.mm.pluginsdk.forward.m) ((qo4.w1) bv4.n0.c(qo4.w1.class))).getClass();
        new com.tencent.mm.pluginsdk.forward.m().ga(gbVar.getActivity(), i1Var, 2, null, new l9(i1Var, gbVar));
        i1Var.f198461i = new h9(i1Var, gbVar);
        i1Var.f198469q = new i9(i1Var, gbVar);
        i1Var.u();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/component/FinderLiveVisitorNoticeQRCodeUIC$initView$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
