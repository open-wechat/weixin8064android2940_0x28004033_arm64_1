package com.tencent.mm.plugin.profile.ui.tab;

import nt0.w6;
import nt0.x7;

/* loaded from: classes9.dex */
public final class u3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.storage.d3 f145365d;

    /* renamed from: e */
    public final /* synthetic */ ContactWidgetTabBizInfo f145366e;

    public u3(com.tencent.mm.storage.d3 d3Var, ContactWidgetTabBizInfo contactWidgetTabBizInfo) {
        this.f145365d = d3Var;
        this.f145366e = contactWidgetTabBizInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.storage.d3 d3Var = this.f145365d;
        if ((d3Var != null ? d3Var.h1() : null) != null) {
            ((w6) x7.a()).d(d3Var.h1());
        }
        ((w6) x7.a()).a(d3Var != null ? d3Var.h1() : null, "", new t3(this.f145366e));
    }
}
