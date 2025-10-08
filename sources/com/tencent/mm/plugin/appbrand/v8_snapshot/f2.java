package com.tencent.mm.plugin.appbrand.v8_snapshot;

import com.tencent.mm.plugin.appbrand.app.PluginAppBrand;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;

@cv4.b(dependencies = {PluginAppBrand.class})
/* loaded from: classes8.dex */
public final class f2 extends bv4.w implements d1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d1 f85457d;

    public f2() {
        k2.f85501a.getClass();
        this.f85457d = k2.f85512l ? a2.f85434d : v.f85583d;
    }

    @Override // com.tencent.mm.plugin.appbrand.v8_snapshot.d1
    public void K6(WxaPkgV8SnapshotInfo snapshotInfo) {
        kotlin.jvm.internal.o.g(snapshotInfo, "snapshotInfo");
        this.f85457d.K6(snapshotInfo);
    }

    @Override // com.tencent.mm.plugin.appbrand.v8_snapshot.d1
    public WxaPkgV8SnapshotInfo M4() {
        return this.f85457d.M4();
    }

    @Override // com.tencent.mm.plugin.appbrand.v8_snapshot.d1
    public void nc(WxaPkgV8SnapshotInfo snapshotInfo) {
        kotlin.jvm.internal.o.g(snapshotInfo, "snapshotInfo");
        this.f85457d.nc(snapshotInfo);
    }

    @Override // com.tencent.mm.plugin.appbrand.v8_snapshot.d1
    public WxaPkgV8SnapshotInfo yf(ICommLibReader reader, l3 category) {
        kotlin.jvm.internal.o.g(reader, "reader");
        kotlin.jvm.internal.o.g(category, "category");
        return this.f85457d.yf(reader, category);
    }
}
