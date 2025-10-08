package com.tencent.mm.plugin.finder.activity.poi.uic;

import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import y42.t2;

/* loaded from: classes2.dex */
public final class e implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderJumpInfo f96225d;

    /* renamed from: e */
    public final /* synthetic */ j f96226e;

    public e(FinderJumpInfo finderJumpInfo, j jVar) {
        this.f96225d = finderJumpInfo;
        this.f96226e = jVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/poi/uic/FinderPoiGroupBuyUIC$bindGroupBuyItem$1$7$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderJumpInfo jumpInfo = this.f96225d;
        kotlin.jvm.internal.o.f(jumpInfo, "$jumpInfo");
        y42.l0 l0Var = new y42.l0(jumpInfo);
        t2 t2Var = t2.f429717a;
        j jVar = this.f96226e;
        t2.g(t2Var, jVar.getContext(), l0Var, 0, null, 12, null);
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.pe(view, "product_item");
        aVar.xd(jVar, 8, 4, false);
        aVar.da(view, new d(jVar));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/poi/uic/FinderPoiGroupBuyUIC$bindGroupBuyItem$1$7$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
