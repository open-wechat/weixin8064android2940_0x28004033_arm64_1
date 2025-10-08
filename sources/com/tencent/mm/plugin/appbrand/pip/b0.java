package com.tencent.mm.plugin.appbrand.pip;

import com.tencent.mm.plugin.appbrand.page.p4;
import com.tencent.mm.plugin.appbrand.page.qd;
import com.tencent.mm.plugin.appbrand.page.u2;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class b0 implements p4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o0 f82332a;

    public b0(o0 o0Var) {
        this.f82332a = o0Var;
    }

    public static boolean a(b0 b0Var, String str, qd qdVar) {
        u2 u2Var;
        if (qd.NAVIGATE_TO == qdVar) {
            o0 o0Var = b0Var.f82332a;
            if (!o0Var.f82436o && (u2Var = o0Var.f82435n) != null && u2Var.getCurrentUrl().equals(str)) {
                m2.j(o0Var.f82422a, "onCreatePage, reuse " + o0.k(o0Var.f82435n), null);
                return true;
            }
        } else {
            b0Var.getClass();
        }
        return false;
    }
}
