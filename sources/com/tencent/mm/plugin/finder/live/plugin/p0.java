package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Message;

/* loaded from: classes3.dex */
public final class p0 implements com.tencent.mm.sdk.platformtools.n3 {

    /* renamed from: d */
    public final /* synthetic */ t0 f107772d;

    public p0(t0 t0Var) {
        this.f107772d = t0Var;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message it) {
        kotlin.jvm.internal.o.g(it, "it");
        if (it.what == 1) {
            this.f107772d.f108332t = it.arg1;
            t0 t0Var = this.f107772d;
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAdVideoTimerPlugin", "startLoop: " + t0Var.f108332t, null);
            t0Var.f108333u.sendMessageDelayed(t0Var.f108333u.obtainMessage(1, 0, 0), 500L);
        }
        return true;
    }
}
