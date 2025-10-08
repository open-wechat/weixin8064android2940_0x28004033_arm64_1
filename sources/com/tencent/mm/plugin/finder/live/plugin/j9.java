package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class j9 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s9 f107060d;

    public j9(s9 s9Var) {
        this.f107060d = s9Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Boolean bool = (Boolean) obj;
        StringBuilder sb6 = new StringBuilder("micIntercomEnable: ");
        sb6.append(bool);
        sb6.append(" trtcSize: ");
        s9 s9Var = this.f107060d;
        sb6.append(s9Var.f108232r.getTRTCDataList().size());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiveCoreAnchor", sb6.toString(), null);
        kotlin.jvm.internal.o.d(bool);
        if (bool.booleanValue()) {
            com.tencent.mm.plugin.finder.live.view.k0.notifySEIMicUserChange$default(s9Var.R0(), new lf0.g(), new lf0.g(), new lf0.g(), true, null, 16, null);
        }
    }
}
