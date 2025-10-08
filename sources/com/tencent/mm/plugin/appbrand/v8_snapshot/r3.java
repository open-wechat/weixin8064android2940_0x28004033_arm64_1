package com.tencent.mm.plugin.appbrand.v8_snapshot;

import com.tencent.mm.plugin.appbrand.utils.j4;

/* loaded from: classes8.dex */
public final class r3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ht4.i0 f85564d;

    /* renamed from: e */
    public final /* synthetic */ s3 f85565e;

    public r3(ht4.i0 i0Var, s3 s3Var) {
        this.f85564d = i0Var;
        this.f85565e = s3Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Exception {
        ht4.i0 db6 = this.f85564d;
        com.tencent.mm.plugin.appbrand.utils.k1.a(db6, "WxaPkgV8SnapshotInfo");
        if (!com.tencent.mm.plugin.appbrand.utils.k1.b(db6, "WxaPkgV8SnapshotInfoV2")) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaPkgV8SnapshotInfoStorage", "migrateTableV2, not need", null);
            return;
        }
        kotlin.jvm.internal.o.g(db6, "db");
        j4 j4Var = new j4(db6, db6.b(Thread.currentThread().getId()), null);
        try {
            s3.x0(this.f85565e, db6);
            com.tencent.mm.plugin.appbrand.utils.k1.a(db6, "WxaPkgV8SnapshotInfoV2");
            bi5.a.a(j4Var, null);
        } finally {
        }
    }
}
