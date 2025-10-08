package com.tencent.mm.plugin.appbrand.app;

import android.app.Activity;
import android.util.SparseIntArray;

/* loaded from: classes8.dex */
public final class h0 {

    /* renamed from: a */
    public final boolean f70768a;

    /* renamed from: b */
    public final SparseIntArray f70769b;

    public h0(f0 f0Var) {
        this.f70768a = com.tencent.mm.plugin.appbrand.ui.s7.h() && com.tencent.mm.app.z.f51272c.equals(com.tencent.mm.plugin.appbrand.task.x0.f84002n);
        this.f70769b = new SparseIntArray();
    }

    public static void a(h0 h0Var, Activity activity) {
        if (activity == null) {
            h0Var.getClass();
            return;
        }
        SparseIntArray sparseIntArray = h0Var.f70769b;
        sparseIntArray.delete(activity.hashCode());
        if (sparseIntArray.size() <= 0) {
            h0 h0Var2 = i0.f70784a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandProcessProfileInit[applaunch][PreloadProfile][preload]", "setSkipMiscPreload %b", Boolean.FALSE);
            i0.f70785b = false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandProcessProfileInit[applaunch][PreloadProfile][preload]", "alive activity count %d", Integer.valueOf(h0Var.f70769b.size()));
    }
}
