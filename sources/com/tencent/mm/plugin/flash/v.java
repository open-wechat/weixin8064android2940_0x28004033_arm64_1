package com.tencent.mm.plugin.flash;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f129057d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d0 f129058e;

    public v(d0 d0Var, b0 b0Var) {
        this.f129058e = d0Var;
        this.f129057d = b0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        d0 d0Var = this.f129058e;
        boolean zA = d0.a(d0Var);
        if (!zA) {
            m2.j("MicroMsg.FaceFlashManagerCamera", "reopen Camera", null);
            g0 g0Var = g0.INSTANCE;
            d0Var.getClass();
            g0Var.idkeyStat(917L, 39L, 1L, false);
            zA = d0.a(d0Var);
        }
        m2.j("MicroMsg.FaceFlashManagerCamera", "isOpenCamera\uff1a%s", Boolean.valueOf(zA));
        g0 g0Var2 = g0.INSTANCE;
        d0Var.getClass();
        g0Var2.idkeyStat(917L, 38L, 1L, false);
        this.f129057d.a(Boolean.valueOf(zA), d0Var);
    }
}
