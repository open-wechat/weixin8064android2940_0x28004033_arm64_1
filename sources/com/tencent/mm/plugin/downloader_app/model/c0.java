package com.tencent.mm.plugin.downloader_app.model;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class c0 implements l44.g0 {

    /* renamed from: d */
    public final /* synthetic */ k0 f91899d;

    public c0(k0 k0Var) {
        this.f91899d = k0Var;
    }

    @Override // l44.g0
    public void onDataChanged() {
        boolean zIsTeenMode = ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
        Boolean boolValueOf = Boolean.valueOf(zIsTeenMode);
        k0 k0Var = this.f91899d;
        m2.j("MicroMsg.GameDownloadFloatBallHelper", "onTeenModeDataChanged isTeenMode: %s, taskList.empty(): %s", boolValueOf, Boolean.valueOf(k0Var.f91920n.isEmpty()));
        if (zIsTeenMode && !k0Var.f91920n.isEmpty() && k0Var.B1()) {
            k0Var.a0();
        }
    }
}
