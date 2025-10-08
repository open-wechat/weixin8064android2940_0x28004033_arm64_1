package com.tencent.mm.plugin.webview.modeltools;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class a1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c1 f173186d;

    public a1(c1 c1Var) {
        this.f173186d = c1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f173186d.f173193a.destroy();
        } catch (Exception e16) {
            m2.s("MicroMsg.WebViewReportOnLeaveHelper", "reportOnLeave, ex = %s", e16.getMessage());
        }
    }
}
