package com.tencent.mm.plugin.voip.widget;

import com.tencent.mm.sdk.platformtools.d4;
import rd5.t0;

/* loaded from: classes13.dex */
public class n implements d4 {

    /* renamed from: d */
    public final /* synthetic */ k f167145d;

    public n(k kVar) {
        this.f167145d = kVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        ((t0) t0.f344539d).B(new m(this));
        return true;
    }
}
