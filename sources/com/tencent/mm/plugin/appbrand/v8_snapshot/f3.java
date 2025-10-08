package com.tencent.mm.plugin.appbrand.v8_snapshot;

import android.os.SystemClock;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.vfs.r6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public final class f3 implements e1 {

    /* renamed from: d */
    public static final f3 f85458d = new f3();

    /* renamed from: e */
    public static final AtomicBoolean f85459e = new AtomicBoolean(false);

    /* renamed from: f */
    public static final Set f85460f = Collections.newSetFromMap(new HashMap());

    @Override // com.tencent.mm.plugin.appbrand.v8_snapshot.e1
    public void Cg(WxaPkgV8SnapshotInfo snapshotInfo) {
        kotlin.jvm.internal.o.g(snapshotInfo, "snapshotInfo");
        t2 t2Var = t2.f85576d;
        ((rd5.t0) rd5.t0.f344539d).q(new z2(snapshotInfo, t2Var), "MicroMsg.WxaCommLibV8SnapshotServiceImpl");
    }

    @Override // com.tencent.mm.plugin.appbrand.v8_snapshot.e1
    public boolean E6(r6 file) {
        kotlin.jvm.internal.o.g(file, "file");
        r6 r6VarC = p2.f85551a.c();
        if (r6VarC == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaCommLibV8SnapshotManager", "isSnapshot, snapshotParentDir is null", null);
            return false;
        }
        String strO = file.o();
        kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
        String strO2 = r6VarC.o();
        kotlin.jvm.internal.o.f(strO2, "getAbsolutePath(...)");
        k2.f85501a.getClass();
        if (k2.f85503c) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotManager", "isSnapshot, filePath: " + strO + ", snapshotParentDirPath: " + strO2, null);
        }
        return wk5.n0.y(strO, strO2, false);
    }

    @Override // com.tencent.mm.plugin.appbrand.v8_snapshot.e1
    public void R5(WxaPkgV8SnapshotInfo snapshotInfo) {
        kotlin.jvm.internal.o.g(snapshotInfo, "snapshotInfo");
        s2 s2Var = s2.f85571d;
        ((rd5.t0) rd5.t0.f344539d).q(new z2(snapshotInfo, s2Var), "MicroMsg.WxaCommLibV8SnapshotServiceImpl");
    }

    @Override // com.tencent.mm.plugin.appbrand.v8_snapshot.e1
    public boolean W8(String wxaPkgPath) {
        kotlin.jvm.internal.o.g(wxaPkgPath, "wxaPkgPath");
        s3 s3VarO = o();
        if (s3VarO != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaPkgV8SnapshotInfoStorage", "selectByWxaPkgPathAllArch, wxaPkgPath: ".concat(wxaPkgPath), null);
            return b(s3VarO.G0(s3VarO.rawQuery("SELECT * FROM WxaPkgV8SnapshotInfoV3 WHERE wxaPkgPath = ?", wxaPkgPath)), r2.f85563d);
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaCommLibV8SnapshotServiceImpl", "deleteSnapshotInfoAllCategory, storage is null", null);
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.v8_snapshot.e1
    public boolean ab(int i16) {
        s3 s3VarO = o();
        if (s3VarO == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaCommLibV8SnapshotServiceImpl", "deleteAllSnapshotDirBelowVersion, storage is null", null);
            return false;
        }
        List listS0 = s3VarO.S0(i16);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listS0) {
            if (((q3) obj).field_wxaPkgVersion > 0) {
                arrayList.add(obj);
            }
        }
        return b(arrayList, r2.f85563d);
    }

    public final boolean b(List list, di5.l lVar) {
        if (list.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotServiceImpl", "batchDeleteSnapshotInfo, daoList is empty", null);
            return false;
        }
        Iterator it = list.iterator();
        boolean z16 = true;
        while (it.hasNext()) {
            WxaPkgV8SnapshotInfo wxaPkgV8SnapshotInfoA = WxaPkgV8SnapshotInfo.f85413v.a((q3) it.next());
            if (wxaPkgV8SnapshotInfoA == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaCommLibV8SnapshotServiceImpl", "batchDeleteSnapshotInfo, create snapshotInfo failure", null);
            } else {
                k2.f85501a.getClass();
                if (k2.f85503c) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotServiceImpl", "batchDeleteSnapshotInfo, snapshotInfo: " + wxaPkgV8SnapshotInfoA, null);
                }
                boolean zA = p2.f85551a.a(wxaPkgV8SnapshotInfoA);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotServiceImpl", "batchDeleteSnapshotInfo, snapshotDeleted: " + zA, null);
                if (!zA || !((Boolean) lVar.invoke(wxaPkgV8SnapshotInfoA.f85418f)).booleanValue()) {
                }
            }
            z16 = false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotServiceImpl", "batchDeleteSnapshotInfo, allDeleted: " + z16, null);
        return z16;
    }

    public final void f() {
        NodeFakeCommLibReader nodeFakeCommLibReader = new NodeFakeCommLibReader(null, 1, null);
        k2 k2Var = k2.f85501a;
        l3 l3Var = l3.f85525i;
        if (k2Var.f(nodeFakeCommLibReader, l3Var)) {
            if (!f85459e.compareAndSet(false, true)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotServiceImpl", "createNodeOnlySnapshotIfNeed, is creating now", null);
                return;
            }
            String strB = j2.b(nodeFakeCommLibReader);
            kotlin.jvm.internal.o.d(strB);
            l(nodeFakeCommLibReader, strB, l3Var, true, v2.f85585d);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.v8_snapshot.e1
    public WxaPkgV8SnapshotInfo i5() {
        k2.f85501a.getClass();
        boolean z16 = k2.f85503c;
        f3 f3Var = f85458d;
        if (!z16) {
            return f3Var.p(new NodeFakeCommLibReader(null, 1, null), l3.f85525i);
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        WxaPkgV8SnapshotInfo wxaPkgV8SnapshotInfoP = f3Var.p(new NodeFakeCommLibReader(null, 1, null), l3.f85525i);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotCommons", "clientQueryNodeOnlySnapshotInfo cost " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms", null);
        return wxaPkgV8SnapshotInfoP;
    }

    /* JADX WARN: Removed duplicated region for block: B:234:0x022f  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l(com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader r40, java.lang.String r41, com.tencent.mm.plugin.appbrand.v8_snapshot.l3 r42, boolean r43, di5.a r44) {
        /*
            Method dump skipped, instructions count: 802
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.v8_snapshot.f3.l(com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader, java.lang.String, com.tencent.mm.plugin.appbrand.v8_snapshot.l3, boolean, di5.a):void");
    }

    public final boolean n(WxaPkgV8SnapshotInfo wxaPkgV8SnapshotInfo) {
        boolean zR0;
        k2.f85501a.getClass();
        if (k2.f85503c) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotServiceImpl", "flushSnapshotInfo, snapshotInfo: " + wxaPkgV8SnapshotInfo, null);
        }
        s3 s3VarO = o();
        if (s3VarO != null) {
            wxaPkgV8SnapshotInfo.getClass();
            q3 q3Var = new q3();
            q3Var.field_arch = wxaPkgV8SnapshotInfo.f85416d;
            q3Var.field_wxaPkgMd5 = wxaPkgV8SnapshotInfo.f85417e;
            q3Var.field_wxaPkgPath = wxaPkgV8SnapshotInfo.f85418f;
            q3Var.field_wxaPkgVersion = wxaPkgV8SnapshotInfo.f85419g;
            q3Var.field_snapshotCategory = wxaPkgV8SnapshotInfo.f85420h.f85527d;
            q3Var.field_snapshotPath = wxaPkgV8SnapshotInfo.f85421i;
            q3Var.field_snapshotLastModified = wxaPkgV8SnapshotInfo.f85422m;
            q3Var.field_snapshotLength = wxaPkgV8SnapshotInfo.f85423n;
            q3Var.field_snapshotBaseConfig = wxaPkgV8SnapshotInfo.f85424o;
            q3Var.field_snapshotMetaInfo = wxaPkgV8SnapshotInfo.f85425p.toString();
            q3Var.field_isNodeSnapshot = wxaPkgV8SnapshotInfo.f85426q;
            q3Var.field_snapshotNodeConfig = wxaPkgV8SnapshotInfo.f85427r;
            q3Var.field_producingSnapshotCount = wxaPkgV8SnapshotInfo.f85428s;
            q3Var.field_consumingSnapshotCount = wxaPkgV8SnapshotInfo.f85429t;
            q3Var.field_recoverCount = wxaPkgV8SnapshotInfo.f85430u;
            zR0 = s3VarO.R0(q3Var);
        } else {
            zR0 = false;
        }
        if (!zR0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaCommLibV8SnapshotServiceImpl", "flushSnapshotInfo, insertOrReplace failure", null);
        }
        return zR0;
    }

    public final s3 o() {
        int i16 = s3.f85572d;
        return (s3) h9.Ma(s3.class);
    }

    @Override // com.tencent.mm.plugin.appbrand.v8_snapshot.e1
    public WxaPkgV8SnapshotInfo o4(ICommLibReader reader, l3 category) {
        kotlin.jvm.internal.o.g(reader, "reader");
        kotlin.jvm.internal.o.g(category, "category");
        k2.f85501a.getClass();
        boolean z16 = k2.f85503c;
        f3 f3Var = f85458d;
        if (!z16) {
            WxaPkgV8SnapshotInfo wxaPkgV8SnapshotInfoP = f3Var.p(reader, category);
            return wxaPkgV8SnapshotInfoP == null ? f3Var.i5() : wxaPkgV8SnapshotInfoP;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        WxaPkgV8SnapshotInfo wxaPkgV8SnapshotInfoP2 = f3Var.p(reader, category);
        if (wxaPkgV8SnapshotInfoP2 == null) {
            wxaPkgV8SnapshotInfoP2 = f3Var.i5();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotCommons", "clientQuerySnapshotInfo cost " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms", null);
        return wxaPkgV8SnapshotInfoP2;
    }

    public final WxaPkgV8SnapshotInfo p(ICommLibReader iCommLibReader, l3 l3Var) {
        q3 q3VarD1;
        String strB = j2.b(iCommLibReader);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotServiceImpl", "querySnapshotInfo, wxaPkgPath: " + strB, null);
        if (q2.f85560a.a()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotServiceImpl", "querySnapshotInfo, block", null);
            return null;
        }
        boolean zB = false;
        if (strB == null || strB.length() == 0) {
            return null;
        }
        s3 s3VarO = o();
        if (s3VarO == null || (q3VarD1 = s3VarO.d1(strB, l3Var)) == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotServiceImpl", "querySnapshotInfo, dao not exist", null);
            return null;
        }
        WxaPkgV8SnapshotInfo wxaPkgV8SnapshotInfoA = WxaPkgV8SnapshotInfo.f85413v.a(q3VarD1);
        if (wxaPkgV8SnapshotInfoA == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaCommLibV8SnapshotServiceImpl", "querySnapshotInfo, create snapshotInfo failure", null);
            return null;
        }
        if (wxaPkgV8SnapshotInfoA.f85419g == iCommLibReader.getF85410d().pkgVersion()) {
            String strB2 = j2.b(iCommLibReader);
            String str = wxaPkgV8SnapshotInfoA.f85418f;
            if (kotlin.jvm.internal.o.b(str, strB2)) {
                zB = kotlin.jvm.internal.o.b("/assets/wxa_library", str) ? true : kotlin.jvm.internal.o.b(wxaPkgV8SnapshotInfoA.f85417e, j2.a(iCommLibReader));
            }
        }
        if (zB) {
            return wxaPkgV8SnapshotInfoA;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotServiceImpl", "querySnapshotInfo, wxaPkgMd5 change, do deleteSnapshotInfo", null);
        s3 s3VarO2 = o();
        if (s3VarO2 != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaPkgV8SnapshotInfoStorage", "selectByWxaPkgPathAllArch, wxaPkgPath: " + strB + ", category: " + l3Var, null);
            b(s3VarO2.G0(s3VarO2.rawQuery("SELECT * FROM WxaPkgV8SnapshotInfoV3 WHERE wxaPkgPath = ? AND snapshotCategory = ?", strB, l3Var.f85527d)), new y2(l3Var));
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaCommLibV8SnapshotServiceImpl", "deleteSnapshotInfo, storage is null", null);
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.v8_snapshot.e1
    public void p4(WxaPkgV8SnapshotInfo snapshotInfo) {
        kotlin.jvm.internal.o.g(snapshotInfo, "snapshotInfo");
        u2 u2Var = u2.f85582d;
        ((rd5.t0) rd5.t0.f344539d).q(new z2(snapshotInfo, u2Var), "MicroMsg.WxaCommLibV8SnapshotServiceImpl");
    }
}
