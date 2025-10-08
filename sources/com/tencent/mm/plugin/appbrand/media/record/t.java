package com.tencent.mm.plugin.appbrand.media.record;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes15.dex */
public class t implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f80904d;

    public t(a0 a0Var) {
        this.f80904d = a0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        m2.j("MicroMsg.Record.AudioRecordMgr", "timer, onTimerExpired to stop record", null);
        this.f80904d.m();
        return true;
    }
}
