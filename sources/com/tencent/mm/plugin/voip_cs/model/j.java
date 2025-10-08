package com.tencent.mm.plugin.voip_cs.model;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes13.dex */
public class j implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f167198d;

    public j(l lVar) {
        this.f167198d = lVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        this.f167198d.b();
        return true;
    }
}
