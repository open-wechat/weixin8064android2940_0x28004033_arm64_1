package com.tencent.mm.plugin.appbrand.menu;

import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public class n0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k6 f81022d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h7 f81023e;

    public n0(o0 o0Var, k6 k6Var, h7 h7Var) {
        this.f81022d = k6Var;
        this.f81023e = h7Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        fa1.c cVarO2 = this.f81022d.o2();
        if (cVarO2 == null) {
            m2.s("MicroMsg.AppBrand.MenuDelegate_Star", "performItemClick, no float ball helper", null);
            return;
        }
        com.tencent.mm.plugin.multitask.i1 i1Var = (com.tencent.mm.plugin.multitask.i1) ((com.tencent.mm.plugin.multitask.j0) bv4.n0.c(com.tencent.mm.plugin.multitask.j0.class));
        if (i1Var.ga()) {
            MultiTaskInfo multiTaskInfo = cVarO2.f13397a;
            boolean z16 = multiTaskInfo != null && i1Var.Ka(multiTaskInfo);
            cVarO2.B(!z16);
            i16 = z16 ? 60 : 59;
        } else {
            cVarO2.B(true);
            i16 = 29;
        }
        int i17 = i16;
        h7 h7Var = this.f81023e;
        com.tencent.mm.plugin.appbrand.report.s0.e(h7Var.getAppId(), h7Var.e1(), i17, "", x8.i1(), 1, 0);
    }
}
