package com.tencent.mm.plugin.wear.model;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes10.dex */
public class l implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f171403d;

    public l(o oVar) {
        this.f171403d = oVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        this.f171403d.d(g.fa().f171413c.f229384a);
        return true;
    }
}
