package com.tencent.mm.plugin.voip.ui;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class v0 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0 f166970d;

    public v0(t0 t0Var) {
        this.f166970d = t0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        m2.j("MicroMsg.VoipVoiceMiniManager", "click small view and time is up we remove it..", null);
        t0 t0Var = this.f166970d;
        t0Var.a(false);
        e4 e4Var = t0Var.f166947c;
        if (e4Var == null) {
            return true;
        }
        e4Var.d();
        return true;
    }
}
