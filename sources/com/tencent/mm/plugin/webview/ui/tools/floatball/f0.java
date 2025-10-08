package com.tencent.mm.plugin.webview.ui.tools.floatball;

import com.tencent.mm.plugin.webview.core.c3;

/* loaded from: classes6.dex */
public final class f0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f174142d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c3 f174143e;

    public f0(String str, c3 c3Var) {
        this.f174142d = str;
        this.f174143e = c3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h0.f174148c.remove(this.f174142d);
        c3 c3Var = this.f174143e;
        if (c3Var.K) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1553L, 11L, 1L, false);
            if (c3Var.K) {
                c3Var.y1();
            }
        }
    }
}
