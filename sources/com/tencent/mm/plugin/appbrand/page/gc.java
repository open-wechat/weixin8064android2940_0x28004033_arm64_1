package com.tencent.mm.plugin.appbrand.page;

import android.text.TextUtils;

/* loaded from: classes8.dex */
public class gc implements db1.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ db1.f f81586d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pc f81587e;

    public gc(pc pcVar, db1.f fVar) {
        this.f81587e = pcVar;
        this.f81586d = fVar;
    }

    @Override // db1.f
    public void V() {
        this.f81586d.V();
    }

    @Override // db1.f
    public void b0() {
        this.f81586d.b0();
        pc pcVar = this.f81587e;
        if (TextUtils.isEmpty(pcVar.A) || !pcVar.i0().g0()) {
            return;
        }
        wc wcVarI0 = pcVar.i0();
        StringBuilder sb6 = new StringBuilder("document.title=\"");
        sb6.append(com.tencent.mm.plugin.appbrand.utils.w2.a(pcVar.A + "(PAUSED)"));
        sb6.append("\"");
        wcVarI0.evaluateJavascript(sb6.toString(), null);
    }
}
