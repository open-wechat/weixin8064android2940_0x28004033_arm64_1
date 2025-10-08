package com.tencent.mm.plugin.wear.model;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes10.dex */
public class t implements d4 {
    public t(u uVar) {
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        g.ya().a(new gh4.a());
        return true;
    }
}
