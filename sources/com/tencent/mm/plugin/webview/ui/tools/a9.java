package com.tencent.mm.plugin.webview.ui.tools;

import android.os.Bundle;
import com.tencent.mm.autogen.events.ApduEngineFuncEvent;

/* loaded from: classes6.dex */
public class a9 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bundle f173871d;

    /* renamed from: e */
    public final /* synthetic */ ApduEngineFuncEvent f173872e;

    public a9(n7 n7Var, Bundle bundle, ApduEngineFuncEvent apduEngineFuncEvent) {
        this.f173871d = bundle;
        this.f173872e = apduEngineFuncEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f173871d.putAll(this.f173872e.f51322h.f213799a);
    }
}
