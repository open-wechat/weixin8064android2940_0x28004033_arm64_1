package com.tencent.mm.plugin.appbrand.report;

import com.tencent.mm.autogen.mmdata.rpt.WeAppVideoCastStruct;

/* loaded from: classes8.dex */
public final class d1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g1 f82749d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f82750e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f82751f;

    public d1(g1 g1Var, int i16, int i17) {
        this.f82749d = g1Var;
        this.f82750e = i16;
        this.f82751f = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            WeAppVideoCastStruct weAppVideoCastStructAa = g1.aa(this.f82749d, this.f82750e);
            weAppVideoCastStructAa.f59976j = this.f82751f;
            weAppVideoCastStructAa.k();
        } catch (Exception e16) {
            e16.getMessage();
        }
    }
}
