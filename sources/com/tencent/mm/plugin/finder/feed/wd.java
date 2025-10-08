package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import java.util.HashMap;
import wq4.g40;
import wq4.h40;

/* loaded from: classes9.dex */
public final class wd extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ ze f105108a;

    public wd(ze zeVar) {
        this.f105108a = zeVar;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        String string;
        String string2;
        kotlin.jvm.internal.o.g(view, "view");
        HashMap map = new HashMap();
        map.put("page_id", "1003");
        ze zeVar = this.f105108a;
        h40 h40Var = zeVar.T;
        String str = "";
        if (h40Var == null || (string = h40Var.getString(0)) == null) {
            string = "";
        }
        map.put("activityId", string);
        g40 g40Var = zeVar.U;
        if (g40Var != null && (string2 = g40Var.getString(0)) != null) {
            str = string2;
        }
        map.put("resource_id", str);
        map.put("enter_sence", zeVar.P);
        map.put("share_content_type", "2");
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa.w4((pp2.qa) mVarC, yc2.r1.J1, map, zeVar.Z, zeVar.f105402p0, null, null, false, 112, null);
    }
}
