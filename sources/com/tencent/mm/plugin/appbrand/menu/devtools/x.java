package com.tencent.mm.plugin.appbrand.menu.devtools;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class x implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ y f80982d;

    public x(y yVar) {
        this.f80982d = yVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        co.a.makeText(this.f80982d.f80983a, "start cpu profiling...", 1).show();
        m2.j("MiroMsg.GameCpuProfile", "start cpu profiling...", null);
    }
}
