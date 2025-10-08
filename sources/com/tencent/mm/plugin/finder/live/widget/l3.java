package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import com.tencent.mm.plugin.finder.live.plugin.el0;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes9.dex */
public final class l3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o3 f112400d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderObject f112401e;

    public l3(o3 o3Var, FinderObject finderObject) {
        this.f112400d = o3Var;
        this.f112401e = finderObject;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveAfterReplayWidget$showUIV1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o3 o3Var = this.f112400d;
        FinderObject finderObject = this.f112401e;
        o3.a(o3Var, finderObject);
        o3Var.getClass();
        HashMap map = new HashMap();
        el0 el0Var = o3Var.f112666b;
        map.put("finder_username", el0Var.X().f355576a);
        map.put("liveid", String.valueOf(el0Var.X().f355588m.getLong(0)));
        map.put("ref_objectid", String.valueOf(finderObject.getId()));
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        yc2.q1 q1Var = yc2.q1.f434312q2;
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strC = fx1.b.c();
        if (strC == null) {
            strC = "";
        }
        pp2.qa.j5(qaVar, q1Var, map, strC, "1002", null, null, false, 112, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAfterReplayWidget$showUIV1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
