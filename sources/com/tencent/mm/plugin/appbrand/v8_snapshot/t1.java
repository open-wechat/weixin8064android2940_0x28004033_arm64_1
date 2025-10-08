package com.tencent.mm.plugin.appbrand.v8_snapshot;

import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;

/* loaded from: classes8.dex */
public final class t1 implements d1 {

    /* renamed from: d, reason: collision with root package name */
    public static final t1 f85575d = new t1();

    @Override // com.tencent.mm.plugin.appbrand.v8_snapshot.d1
    public void K6(WxaPkgV8SnapshotInfo snapshotInfo) {
        kotlin.jvm.internal.o.g(snapshotInfo, "snapshotInfo");
        d1 d1Var = (d1) bv4.n0.c(d1.class);
        if (d1Var != null) {
            d1Var.K6(snapshotInfo);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.v8_snapshot.d1
    public WxaPkgV8SnapshotInfo M4() {
        d1 d1Var = (d1) bv4.n0.c(d1.class);
        if (d1Var != null) {
            return d1Var.M4();
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.v8_snapshot.d1
    public void nc(WxaPkgV8SnapshotInfo snapshotInfo) {
        kotlin.jvm.internal.o.g(snapshotInfo, "snapshotInfo");
        d1 d1Var = (d1) bv4.n0.c(d1.class);
        if (d1Var != null) {
            d1Var.nc(snapshotInfo);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.v8_snapshot.d1
    public WxaPkgV8SnapshotInfo yf(ICommLibReader reader, l3 category) {
        kotlin.jvm.internal.o.g(reader, "reader");
        kotlin.jvm.internal.o.g(category, "category");
        d1 d1Var = (d1) bv4.n0.c(d1.class);
        if (d1Var != null) {
            return d1Var.yf(reader, category);
        }
        return null;
    }
}
