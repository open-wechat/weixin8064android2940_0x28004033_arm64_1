package com.tencent.mm.plugin.appbrand.v8_snapshot;

import com.eclipsesource.mmv8.V8;
import com.eclipsesource.mmv8.snapshot.ContextBootstrapParams;
import com.eclipsesource.mmv8.snapshot.CreateSnapshotParams;
import com.eclipsesource.mmv8.snapshot.CreateSnapshotResult;
import com.eclipsesource.mmv8.snapshot.SnapshotCreator;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;

/* loaded from: classes8.dex */
public final class l2 {

    /* renamed from: a, reason: collision with root package name */
    public static final l2 f85521a = new l2();

    public final CreateSnapshotResult a(ICommLibReader commLibReader, WxaPkgV8SnapshotInfo snapshotInfo) {
        CreateSnapshotParams createSnapshotParams;
        String strI;
        kotlin.jvm.internal.o.g(commLibReader, "commLibReader");
        kotlin.jvm.internal.o.g(snapshotInfo, "snapshotInfo");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotCreateLogic", "doCreateNodeOnlySnapshot, commLibReader: " + commLibReader, null);
        boolean z16 = fk.x.f230164a;
        k1 k1Var = k1.f85499b;
        k1Var.getClass();
        p1 p1Var = k1Var.f85500a;
        p1Var.getClass();
        r6 r6VarB = p2.f85551a.b(snapshotInfo);
        if (r6VarB == null || (strI = w6.i(r6VarB.o(), true)) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaCommLibCreateSnapshotParamsCreator", "WxaCommLibFeatureCreateSnapshotParamsCreator#createNodeOnly, snapshotDirPath is null", null);
            createSnapshotParams = null;
        } else {
            createSnapshotParams = new CreateSnapshotParams(false, null, ph5.c0.d(new ContextBootstrapParams.Builder().name(WxaPkgV8SnapshotInfo.f85413v.b(snapshotInfo.f85420h)).setupNodeEnv(true).build()), null, o1.f85547a, strI);
        }
        if (createSnapshotParams == null) {
            return new CreateSnapshotResult.Failure(-203, "Create params failure");
        }
        j3.f85495a.q(commLibReader, createSnapshotParams);
        p1Var.getClass();
        if ("".length() > 0) {
            p1Var.getClass();
            V8.setFlags("");
        }
        CreateSnapshotResult createSnapshotResultCreate = SnapshotCreator.create(createSnapshotParams);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotCreateLogic", "doCreateNodeOnlySnapshot, result: " + createSnapshotResultCreate, null);
        kotlin.jvm.internal.o.d(createSnapshotResultCreate);
        return createSnapshotResultCreate;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0169, code lost:
    
        if (r27 == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x016b, code lost:
    
        if (r10 != false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x016d, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibCreateSnapshotParamsCreator", "WxaCommLibFeatureCreateSnapshotParamsCreator#create, node context not added, add it first", null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0184, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x018d, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x018e, code lost:
    
        r13.add(0, new com.eclipsesource.mmv8.snapshot.ContextBootstrapParams.Builder().name(com.tencent.mm.plugin.appbrand.v8_snapshot.WxaPkgV8SnapshotInfo.f85413v.b(com.tencent.mm.plugin.appbrand.v8_snapshot.l3.f85525i)).setupNodeEnv(true).build());
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0192, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0195, code lost:
    
        r3 = true;
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0197, code lost:
    
        r0 = new com.eclipsesource.mmv8.snapshot.CreateSnapshotParams(true, r12, r13, null, com.tencent.mm.plugin.appbrand.v8_snapshot.o1.f85547a, r16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01a2, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.eclipsesource.mmv8.snapshot.CreateSnapshotResult b(com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader r25, com.tencent.mm.plugin.appbrand.v8_snapshot.WxaPkgV8SnapshotInfo r26, boolean r27) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 521
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.v8_snapshot.l2.b(com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader, com.tencent.mm.plugin.appbrand.v8_snapshot.WxaPkgV8SnapshotInfo, boolean):com.eclipsesource.mmv8.snapshot.CreateSnapshotResult");
    }
}
