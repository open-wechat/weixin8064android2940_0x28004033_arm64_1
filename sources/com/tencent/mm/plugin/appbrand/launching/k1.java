package com.tencent.mm.plugin.appbrand.launching;

import android.content.Intent;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public class k1 implements Runnable {
    public k1(l1 l1Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        co.a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, R.string.f45998is, 0).show();
        try {
            Intent intent = new Intent();
            intent.addFlags(268435456).addFlags(67108864);
            oq4.l.u(com.tencent.mm.sdk.platformtools.a3.f181960a, "com.tencent.mm.ui.LauncherUI", intent, null);
        } catch (Exception unused) {
        }
    }
}
