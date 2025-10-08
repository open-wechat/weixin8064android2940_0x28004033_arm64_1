package com.tencent.mm.plugin.webview.ui.tools.media;

import android.app.Activity;
import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes3.dex */
public final class m0 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f175742d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f175743e;

    public m0(n0 n0Var, Activity activity) {
        this.f175742d = n0Var;
        this.f175743e = activity;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        boolean z16 = ((Bundle) obj).getBoolean("ret", true);
        Activity activity = this.f175743e;
        n0 n0Var = this.f175742d;
        if (z16) {
            x3.h(new k0(activity, n0Var));
            return;
        }
        n0Var.getClass();
        m2.s("MicroMsg.MPVideoTransmit", "share fail", null);
        x3.h(new l0(activity, n0Var));
    }
}
