package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;

/* loaded from: classes3.dex */
public final class n7 implements n92.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q7 f107530a;

    public n7(q7 q7Var) {
        this.f107530a = q7Var;
    }

    public void a(xd2.p linkUser) {
        kotlin.jvm.internal.o.g(linkUser, "linkUser");
        q7 q7Var = this.f107530a;
        com.tencent.mm.sdk.platformtools.m2.j(q7Var.f107933q, "onAcceptItemClick user: " + linkUser.f422719a, null);
        q7Var.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("PARAM_FINDER_LIVE_MIC_ID", linkUser.f422724f);
        q7Var.f107932p.statusChange(aj0.b.f3837x3, bundle);
    }

    public void b(xd2.p linkUser) {
        kotlin.jvm.internal.o.g(linkUser, "linkUser");
        Bundle bundle = new Bundle();
        bundle.putString("PARAM_FINDER_LIVE_MIC_ID", linkUser.f422724f);
        this.f107530a.f107932p.statusChange(aj0.b.f3843y3, bundle);
    }
}
