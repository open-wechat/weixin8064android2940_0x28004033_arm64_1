package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class c8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f154342d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f154343e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f154344f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f154345g;

    public c8(x7 x7Var, int i16, String str, boolean z16, int i17) {
        this.f154342d = i16;
        this.f154343e = str;
        this.f154344f = z16;
        this.f154345g = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.UploadManager$5");
        if (l4.Fd()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UploadManager", "is invalid to getSnsInfoStorage", null);
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.UploadManager$5");
            return;
        }
        boolean z16 = this.f154344f;
        int i16 = this.f154345g;
        int i17 = this.f154342d;
        l3 l3Var = new l3(i17, this.f154343e, z16, i16);
        l4.Hb().u(i17, l3Var.hashCode());
        rg0.j1.i();
        rg0.j1.n().f345592b.g(l3Var);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.UploadManager$5");
    }
}
