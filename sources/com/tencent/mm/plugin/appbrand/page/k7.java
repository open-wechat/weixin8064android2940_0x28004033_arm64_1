package com.tencent.mm.plugin.appbrand.page;

import com.tencent.mm.plugin.appbrand.appusage.LocalUsageInfo;

/* loaded from: classes8.dex */
public class k7 implements com.tencent.mm.plugin.appbrand.widget.recent.z1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h7 f81715a;

    public k7(h7 h7Var) {
        this.f81715a = h7Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.recent.z1
    public LocalUsageInfo getScene() {
        if (this.f81715a.isRunning()) {
            return new LocalUsageInfo(this.f81715a.T1().a0().f28810x, this.f81715a.T1().i0().f258267e, this.f81715a.T1().i0().f258277r.f71036d, this.f81715a.T1().i0().f258277r.pkgVersion, this.f81715a.T1().i0().f258266d, this.f81715a.T1().i0().f28827v, this.f81715a.T1().i0().f258268f, false, this.f81715a.T1().i0().f28826p0, 0L);
        }
        return null;
    }
}
