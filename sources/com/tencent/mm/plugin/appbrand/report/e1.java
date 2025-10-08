package com.tencent.mm.plugin.appbrand.report;

import com.tencent.mm.autogen.mmdata.rpt.WeAppVideoCastStruct;

/* loaded from: classes8.dex */
public final class e1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ g1 f82758d;

    /* renamed from: e */
    public final /* synthetic */ int f82759e;

    /* renamed from: f */
    public final /* synthetic */ boolean f82760f;

    /* renamed from: g */
    public final /* synthetic */ String f82761g;

    /* renamed from: h */
    public final /* synthetic */ String f82762h;

    public e1(g1 g1Var, int i16, boolean z16, String str, String str2) {
        this.f82758d = g1Var;
        this.f82759e = i16;
        this.f82760f = z16;
        this.f82761g = str;
        this.f82762h = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            WeAppVideoCastStruct weAppVideoCastStructAa = g1.aa(this.f82758d, this.f82759e);
            boolean z16 = this.f82760f;
            String str = this.f82761g;
            String str2 = this.f82762h;
            weAppVideoCastStructAa.f59977k = z16 ? 1L : 0L;
            weAppVideoCastStructAa.f59979m = weAppVideoCastStructAa.b("ModelName", str, true);
            weAppVideoCastStructAa.f59980n = weAppVideoCastStructAa.b("ManuFacturer", str2, true);
            weAppVideoCastStructAa.k();
        } catch (Exception e16) {
            e16.getMessage();
        }
    }
}
