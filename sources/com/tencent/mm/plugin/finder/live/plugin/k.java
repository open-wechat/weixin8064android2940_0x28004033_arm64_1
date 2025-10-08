package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class k extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f107116a;

    public k(Object obj) {
        this.f107116a = obj;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        String string;
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0 p0Var = (yc2.p0) mVarC;
            yc2.u3 u3Var = yc2.u3.f434607e;
            Object obj = this.f107116a;
            String strT = ah0.v.t(((qd2.h0) obj).f335587w);
            wq4.h3 h3Var = ((qd2.h0) obj).f335588x;
            if (h3Var == null || (string = h3Var.getString(3)) == null) {
                string = "";
            }
            String strT2 = ah0.v.t(((qd2.h0) obj).f335587w);
            String str = ((qd2.h0) obj).E;
            if (str == null) {
                str = "";
            }
            yc2.p0.Zb(p0Var, u3Var, null, strT, string, strT2, str, ((qd2.h0) obj).F, ((qd2.h0) obj).G, null, null, null, null, false, null, 16128, null);
        }
    }
}
