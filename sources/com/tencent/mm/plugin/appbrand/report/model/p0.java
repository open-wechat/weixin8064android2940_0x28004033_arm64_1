package com.tencent.mm.plugin.appbrand.report.model;

import com.tencent.mm.plugin.appbrand.report.n2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public abstract class p0 implements o0 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f82971a = false;

    /* renamed from: b, reason: collision with root package name */
    public boolean f82972b = false;

    public p0(m0 m0Var) {
    }

    public final void a() {
        if (this.f82972b || this.f82971a) {
            return;
        }
        kv_14609 kv_14609Var = ((m0) this).f82968c;
        m2.j("MicroMsg.AppBrand.Report.kv_14609", "report %s", kv_14609Var.toString());
        ql3.f.INSTANCE.c(14609, kv_14609Var.f82935g, Integer.valueOf(kv_14609Var.f82936h), n2.b(a3.f181960a), Integer.valueOf(kv_14609Var.f82938m), Integer.valueOf(kv_14609Var.f82939n), Long.valueOf(kv_14609Var.f82940o), Integer.valueOf(kv_14609Var.f82941p ? 1 : 0), Integer.valueOf(kv_14609Var.f82942q ? 1 : 0), Integer.valueOf(kv_14609Var.f82943r ? 1 : 0), Integer.valueOf(kv_14609Var.f82944s), Integer.valueOf(kv_14609Var.f82945t), Integer.valueOf(kv_14609Var.f82946u), kv_14609Var.f82937i, Long.valueOf(kv_14609Var.f82947v), Long.valueOf(kv_14609Var.f82948w), kv_14609Var.A, Long.valueOf(kv_14609Var.f82949x), Long.valueOf(kv_14609Var.f82950y), Integer.valueOf(kv_14609Var.f82951z), Integer.valueOf(kv_14609Var.B), Integer.valueOf(kv_14609Var.C), Integer.valueOf(kv_14609Var.D), Long.valueOf(kv_14609Var.E), Integer.valueOf(kv_14609Var.F), Integer.valueOf(kv_14609Var.G), Integer.valueOf(kv_14609Var.H), Integer.valueOf(kv_14609Var.I), Long.valueOf(kv_14609Var.f82931J), Integer.valueOf(kv_14609Var.K), Integer.valueOf(kv_14609Var.L ? 1 : 0));
        this.f82971a = true;
    }
}
