package com.tencent.mm.plugin.appbrand.v8_snapshot;

import android.os.SystemClock;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;

/* loaded from: classes8.dex */
public final class a2 implements d1 {

    /* renamed from: d, reason: collision with root package name */
    public static final a2 f85434d = new a2();

    @Override // com.tencent.mm.plugin.appbrand.v8_snapshot.d1
    public void K6(WxaPkgV8SnapshotInfo snapshotInfo) {
        kotlin.jvm.internal.o.g(snapshotInfo, "snapshotInfo");
        df0.a.d(snapshotInfo, x1.f85589a);
    }

    @Override // com.tencent.mm.plugin.appbrand.v8_snapshot.d1
    public WxaPkgV8SnapshotInfo M4() {
        WxaPkgV8SnapshotInfo wxaPkgV8SnapshotInfo;
        k2 k2Var = k2.f85501a;
        k2Var.getClass();
        boolean z16 = k2.f85503c;
        IPCVoid iPCVoid = IPCVoid.f64407d;
        if (z16) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            NodeFakeCommLibReader nodeFakeCommLibReader = new NodeFakeCommLibReader(null, 1, null);
            if (k2Var.f(nodeFakeCommLibReader, l3.f85525i)) {
                try {
                    wxaPkgV8SnapshotInfo = (WxaPkgV8SnapshotInfo) df0.a.d(iPCVoid, y1.f85599a);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WxaCommLibV8SnapshotClientImpl", e16, "queryUsableNodeOnlySnapshotInfo failure", new Object[0]);
                }
                if (wxaPkgV8SnapshotInfo != null) {
                    if (!wxaPkgV8SnapshotInfo.a(nodeFakeCommLibReader, true)) {
                        wxaPkgV8SnapshotInfo = null;
                    }
                    if (wxaPkgV8SnapshotInfo != null) {
                        j1 j1Var = j1.f85489a;
                        k2Var.getClass();
                        j1Var.a(k2.f85515o);
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotCommons", "queryUsableNodeOnlySnapshotInfo cost " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms", null);
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotClientImpl", "queryUsableNodeOnlySnapshotInfo, ban by config", null);
            }
            wxaPkgV8SnapshotInfo = null;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotCommons", "queryUsableNodeOnlySnapshotInfo cost " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms", null);
        } else {
            NodeFakeCommLibReader nodeFakeCommLibReader2 = new NodeFakeCommLibReader(null, 1, null);
            if (!k2Var.f(nodeFakeCommLibReader2, l3.f85525i)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotClientImpl", "queryUsableNodeOnlySnapshotInfo, ban by config", null);
                return null;
            }
            try {
                wxaPkgV8SnapshotInfo = (WxaPkgV8SnapshotInfo) df0.a.d(iPCVoid, y1.f85599a);
                if (wxaPkgV8SnapshotInfo == null) {
                    return null;
                }
                if (!wxaPkgV8SnapshotInfo.a(nodeFakeCommLibReader2, true)) {
                    wxaPkgV8SnapshotInfo = null;
                }
                if (wxaPkgV8SnapshotInfo == null) {
                    return null;
                }
                j1 j1Var2 = j1.f85489a;
                k2Var.getClass();
                j1Var2.a(k2.f85515o);
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WxaCommLibV8SnapshotClientImpl", e17, "queryUsableNodeOnlySnapshotInfo failure", new Object[0]);
                return null;
            }
        }
        return wxaPkgV8SnapshotInfo;
    }

    @Override // com.tencent.mm.plugin.appbrand.v8_snapshot.d1
    public void nc(WxaPkgV8SnapshotInfo snapshotInfo) {
        kotlin.jvm.internal.o.g(snapshotInfo, "snapshotInfo");
        df0.a.d(snapshotInfo, v1.f85584a);
    }

    @Override // com.tencent.mm.plugin.appbrand.v8_snapshot.d1
    public WxaPkgV8SnapshotInfo yf(ICommLibReader reader, l3 category) {
        WxaPkgV8SnapshotInfo wxaPkgV8SnapshotInfo;
        kotlin.jvm.internal.o.g(reader, "reader");
        kotlin.jvm.internal.o.g(category, "category");
        k2 k2Var = k2.f85501a;
        k2Var.getClass();
        if (k2.f85503c) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (k2Var.e(reader, category)) {
                try {
                    wxaPkgV8SnapshotInfo = (WxaPkgV8SnapshotInfo) df0.a.d(new WxaCommLibV8SnapshotClientImpl$QuerySnapshotInfoParams(reader, category), z1.f85601a);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WxaCommLibV8SnapshotClientImpl", e16, "queryUsableSnapshotInfo failure", new Object[0]);
                }
                if (wxaPkgV8SnapshotInfo != null) {
                    if (!wxaPkgV8SnapshotInfo.a(reader, k2Var.f(reader, category))) {
                        wxaPkgV8SnapshotInfo = null;
                    }
                    if (wxaPkgV8SnapshotInfo != null) {
                        j1 j1Var = j1.f85489a;
                        k2Var.getClass();
                        j1Var.a(k2.f85515o);
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotCommons", "queryUsableSnapshotInfo cost " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms", null);
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotClientImpl", "queryUsableSnapshotInfo, ban by config", null);
            }
            wxaPkgV8SnapshotInfo = null;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotCommons", "queryUsableSnapshotInfo cost " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms", null);
        } else {
            if (!k2Var.e(reader, category)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotClientImpl", "queryUsableSnapshotInfo, ban by config", null);
                return null;
            }
            try {
                wxaPkgV8SnapshotInfo = (WxaPkgV8SnapshotInfo) df0.a.d(new WxaCommLibV8SnapshotClientImpl$QuerySnapshotInfoParams(reader, category), z1.f85601a);
                if (wxaPkgV8SnapshotInfo == null) {
                    return null;
                }
                if (!wxaPkgV8SnapshotInfo.a(reader, k2Var.f(reader, category))) {
                    wxaPkgV8SnapshotInfo = null;
                }
                if (wxaPkgV8SnapshotInfo == null) {
                    return null;
                }
                j1 j1Var2 = j1.f85489a;
                k2Var.getClass();
                j1Var2.a(k2.f85515o);
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WxaCommLibV8SnapshotClientImpl", e17, "queryUsableSnapshotInfo failure", new Object[0]);
                return null;
            }
        }
        return wxaPkgV8SnapshotInfo;
    }
}
