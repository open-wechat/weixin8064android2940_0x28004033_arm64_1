package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import wq4.al2;

/* loaded from: classes8.dex */
public final class fx implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qy f126401d;

    public fx(qy qyVar) {
        this.f126401d = qyVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC$initView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        qy qyVar = this.f126401d;
        Activity context = qyVar.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[5];
        lVarArr[0] = new oh5.l("view_id", "projection_break");
        lVarArr[1] = new oh5.l("feed_id", ah0.v.t(qyVar.f127557y));
        lVarArr[2] = new oh5.l("comment_scene", al2VarJ3 != null ? Integer.valueOf(al2VarJ3.getInteger(5)) : null);
        lVarArr[3] = new oh5.l("projection_source", Integer.valueOf(qyVar.D));
        lVarArr[4] = new oh5.l("projection_time", Long.valueOf(nt0.kc.c() - qyVar.E));
        ((kq1.a) vVar).lc("view_clk", ph5.c1.j(lVarArr), 25496);
        com.tencent.mm.sdk.platformtools.m2.j("FinderProjectionScreenUIC", "breakDevice: " + qyVar.f127555w, null);
        t21.h hVar = qyVar.f127555w;
        if (hVar == null) {
            qyVar.z0();
        } else {
            hVar.e(new jy(qyVar));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC$initView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
