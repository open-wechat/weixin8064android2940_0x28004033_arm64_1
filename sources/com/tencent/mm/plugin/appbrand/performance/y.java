package com.tencent.mm.plugin.appbrand.performance;

import android.content.res.Configuration;
import com.tencent.matrix.lifecycle.owners.ProcessDeepBackgroundOwner;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.tinker.entry.ApplicationLike;
import rd5.t0;

/* loaded from: classes6.dex */
public final class y implements sg0.q {

    /* renamed from: d, reason: collision with root package name */
    public final boolean f82293d;

    public y() {
        boolean z16;
        if (System.currentTimeMillis() % 100 == 1 || vs4.c.a() || v9.f182560b) {
            z16 = true;
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        this.f82293d = z16;
    }

    @Override // sg0.q
    public void Df(ApplicationLike applicationLike, Configuration configuration) {
    }

    @Override // sg0.q
    public void H3(ApplicationLike applicationLike, int i16) {
        if (this.f82293d && !ProcessDeepBackgroundOwner.INSTANCE.isBackground()) {
            ((t0) t0.f344539d).h(new w(this, i16), "MemoryNegativeFeedbackReporter");
        }
    }

    @Override // sg0.q
    public void H4(ApplicationLike applicationLike) {
        if (this.f82293d && !ProcessDeepBackgroundOwner.INSTANCE.isBackground()) {
            ((t0) t0.f344539d).h(new x(this), "MemoryNegativeFeedbackReporter");
        }
    }

    @Override // sg0.q
    public void pc(ApplicationLike applicationLike) {
    }
}
