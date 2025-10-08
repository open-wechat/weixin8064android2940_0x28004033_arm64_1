package com.tencent.mm.plugin.appbrand.report.quality;

import java.util.HashMap;

/* loaded from: classes8.dex */
public class n0 extends com.tencent.mm.plugin.appbrand.v0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f83163d;

    public n0(String str) {
        this.f83163d = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void c() {
        HashMap map = (HashMap) r0.f83218m;
        String str = this.f83163d;
        map.remove(str);
        com.tencent.mm.plugin.appbrand.x0.e(str, this);
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void e(com.tencent.mm.plugin.appbrand.w0 w0Var) {
        r0.c(this.f83163d, 2);
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void g() {
        r0.c(this.f83163d, 3);
    }
}
