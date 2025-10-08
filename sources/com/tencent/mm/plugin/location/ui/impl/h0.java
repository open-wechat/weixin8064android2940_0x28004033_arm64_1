package com.tencent.mm.plugin.location.ui.impl;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class h0 implements x03.u0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o0 f136148a;

    public h0(o0 o0Var) {
        this.f136148a = o0Var;
    }

    public void a(int i16, String str) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10997, "7", "", 0, 0);
        b13.t0 t0Var = this.f136148a.Z;
        t0Var.getClass();
        Context context = a3.f181960a;
        if (x8.K0(str)) {
            str = i16 == 0 ? context.getString(R.string.ggl) : i16 == 1 ? context.getString(R.string.ggq) : i16 == 2 ? context.getString(R.string.ggr) : null;
        }
        tw4.e1.D(t0Var.f11056a, str, "", t0Var.f11058c.getString(R.string.f46478x1), false, new b13.r0(t0Var, i16));
    }
}
