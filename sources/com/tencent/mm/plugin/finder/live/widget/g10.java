package com.tencent.mm.plugin.finder.live.widget;

import android.os.Bundle;

/* loaded from: classes3.dex */
public final class g10 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k20 f111851d;

    public g10(k20 k20Var) {
        this.f111851d = k20Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_IS_ENTERING_COMMENT", true);
        this.f111851d.f112263b.statusChange(aj0.b.X, bundle);
    }
}
