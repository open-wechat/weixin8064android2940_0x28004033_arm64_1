package com.tencent.mm.plugin.appbrand.menu.devtools;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class b0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c0 f80929d;

    public b0(c0 c0Var) {
        this.f80929d = c0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        c0 c0Var = this.f80929d;
        co.a.makeText(c0Var.f80931a, c0Var.f80932b + " exported.", 1).show();
        m2.j("MiroMsg.GameHeapProfile", "v8DumpSnapshot to :%s", c0Var.f80932b);
    }
}
