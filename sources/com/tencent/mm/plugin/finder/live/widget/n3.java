package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes9.dex */
public final class n3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ o3 f112575d;

    /* renamed from: e */
    public final /* synthetic */ FinderObject f112576e;

    public n3(o3 o3Var, FinderObject finderObject) {
        this.f112575d = o3Var;
        this.f112576e = finderObject;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveAfterReplayWidget$showUIV2$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderObject finderObject = this.f112576e;
        o3 o3Var = this.f112575d;
        o3.a(o3Var, finderObject);
        com.tencent.mm.sdk.platformtools.m2.j(o3Var.f112667c, "report v2 clicked", null);
        HashMap map = new HashMap();
        map.put("liveid", String.valueOf(o3Var.f112666b.X().f355588m.getLong(0)));
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        yc2.q1 q1Var = yc2.q1.L2;
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strC = fx1.b.c();
        if (strC == null) {
            strC = "";
        }
        String str = strC;
        yc2.m1 m1Var = yc2.m1.f434097d;
        pp2.qa.j5(qaVar, q1Var, map, str, "temp_30", null, null, false, 112, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAfterReplayWidget$showUIV2$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
