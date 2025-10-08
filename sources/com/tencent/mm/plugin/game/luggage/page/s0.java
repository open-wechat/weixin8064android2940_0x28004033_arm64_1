package com.tencent.mm.plugin.game.luggage.page;

import android.webkit.ValueCallback;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class s0 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Runnable f131521a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x0 f131522b;

    public s0(x0 x0Var, Runnable runnable) {
        this.f131522b = x0Var;
        this.f131521a = runnable;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        String str = (String) obj;
        x0 x0Var = this.f131522b;
        try {
            x0Var.S1 = (long) Double.parseDouble(str);
        } catch (NumberFormatException unused) {
            x0Var.S1 = 0L;
        }
        m2.j("MicroMsg.GameWebPage", "FCP_Content:%s, FCP_Value:%d", str, Long.valueOf(x0Var.S1));
        Runnable runnable = this.f131521a;
        if (runnable != null) {
            runnable.run();
        }
    }
}
