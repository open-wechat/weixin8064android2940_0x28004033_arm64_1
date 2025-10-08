package com.tencent.mm.ui.chatting;

import android.content.Context;
import android.content.Intent;

/* loaded from: classes7.dex */
public final class e6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i6 f188499d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Intent f188500e;

    public e6(i6 i6Var, Intent intent) {
        this.f188499d = i6Var;
        this.f188500e = intent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        Context context = this.f188499d.f189608b;
        ((cs.c) i0Var).getClass();
        com.tencent.mm.pluginsdk.model.app.w.u(context, this.f188500e, "QQ", null, null);
    }
}
