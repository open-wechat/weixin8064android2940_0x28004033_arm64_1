package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.plugin.finder.live.plugin.uc0;
import java.util.Map;

/* loaded from: classes3.dex */
public final class dd implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public static final dd f104183a = new dd();

    @Override // tq1.a
    public final Map b(String str) {
        uc0 uc0Var;
        qb2.nc ncVar = qb2.nc.f334681a;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = qb2.nc.f334687d;
        boolean z16 = false;
        if (k0Var != null && (uc0Var = (uc0) k0Var.getPlugin(uc0.class)) != null && uc0Var.u0() == 0) {
            z16 = true;
        }
        return z16 ? ph5.b1.d(new oh5.l("page_type", 1)) : ph5.q0.f327432d;
    }
}
