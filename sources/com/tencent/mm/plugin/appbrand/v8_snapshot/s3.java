package com.tencent.mm.plugin.appbrand.v8_snapshot;

import android.database.Cursor;
import gl.mc;
import gl.nc;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* loaded from: classes8.dex */
public final class s3 extends ht4.l0 {

    /* renamed from: d, reason: collision with root package name */
    public static final int f85572d;

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f85573e;

    static {
        int i16 = vn.w0.q() ? 2 : 1;
        f85572d = i16;
        f85573e = new String[]{ht4.l0.getCreateSQLs(q3.R, "WxaPkgV8SnapshotInfoV3")};
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaPkgV8SnapshotInfoStorage", "<cinit>, ARCH: " + i16, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s3(ht4.i0 db6) {
        super(db6, q3.R, "WxaPkgV8SnapshotInfoV3", nc.f251363w);
        kotlin.jvm.internal.o.g(db6, "db");
        ((rd5.t0) rd5.t0.f344539d).p(new r3(db6, this));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ph5.p0] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v4 */
    public static final boolean x0(s3 s3Var, ht4.i0 i0Var) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        Collection<mc> collection;
        boolean z16;
        s3Var.getClass();
        Cursor cursorJ = i0Var.j("SELECT * FROM WxaPkgV8SnapshotInfoV2", null);
        ?? arrayList = ph5.p0.f327427d;
        if (cursorJ != null) {
            try {
                if (cursorJ.moveToFirst()) {
                    arrayList = new ArrayList();
                    do {
                        mc mcVar = new mc();
                        mcVar.convertFrom(cursorJ);
                        arrayList.add(mcVar);
                    } while (cursorJ.moveToNext());
                }
                ai5.b.a(cursorJ, null);
                collection = arrayList;
            } finally {
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaPkgV8SnapshotInfoStorage", "convertV2List, cursor is null", null);
            collection = arrayList;
        }
        if (collection.isEmpty()) {
            z16 = true;
        } else {
            for (mc v26 : collection) {
                String[] strArr = q3.Q;
                kotlin.jvm.internal.o.g(v26, "v2");
                q3 q3Var = new q3();
                q3Var.field_arch = v26.field_arch;
                q3Var.field_wxaPkgMd5 = v26.field_wxaPkgMd5;
                q3Var.field_wxaPkgPath = v26.field_wxaPkgPath;
                q3Var.field_wxaPkgVersion = v26.field_wxaPkgVersion;
                q3Var.field_snapshotCategory = v26.field_snapshotCategory;
                q3Var.field_snapshotPath = v26.field_snapshotPath;
                q3Var.field_snapshotLastModified = v26.field_snapshotLastModified;
                q3Var.field_snapshotLength = v26.field_snapshotLength;
                q3Var.field_snapshotBaseConfig = v26.field_produceSnapshotConfig;
                q3Var.field_snapshotMetaInfo = v26.field_snapshotMetaInfo;
                z16 = false;
                q3Var.field_isNodeSnapshot = false;
                q3Var.field_snapshotNodeConfig = null;
                q3Var.field_producingSnapshotCount = v26.field_producingSnapshotCount;
                q3Var.field_consumingSnapshotCount = v26.field_consumingSnapshotCount;
                q3Var.field_recoverCount = v26.field_recoverCount;
                if (!s3Var.R0(q3Var)) {
                    break;
                }
            }
            z16 = true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaPkgV8SnapshotInfoStorage", "migrateTableV2, success: " + z16, null);
        return z16;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [ph5.p0] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v3 */
    public final List G0(Cursor cursor) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        List list;
        ?? arrayList = ph5.p0.f327427d;
        if (cursor != null) {
            try {
                if (cursor.moveToFirst()) {
                    arrayList = new ArrayList();
                    do {
                        q3 q3Var = new q3();
                        q3Var.convertFrom(cursor);
                        arrayList.add(q3Var);
                    } while (cursor.moveToNext());
                }
                ai5.b.a(cursor, null);
                list = arrayList;
            } finally {
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaPkgV8SnapshotInfoStorage", "convertList, cursor is null", null);
            list = arrayList;
        }
        return list;
    }

    public final q3 O0(String wxaPkgPath, l3 category) {
        kotlin.jvm.internal.o.g(wxaPkgPath, "wxaPkgPath");
        kotlin.jvm.internal.o.g(category, "category");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaPkgV8SnapshotInfoStorage", "deleteByWxaPkgPath, wxaPkgPath: " + wxaPkgPath + ", category: " + category, null);
        q3 q3Var = new q3();
        q3Var.field_arch = f85572d;
        q3Var.field_wxaPkgPath = wxaPkgPath;
        q3Var.field_snapshotCategory = category.f85527d;
        String[] strArr = q3.Q;
        if (delete(q3Var, (String[]) Arrays.copyOf(q3.Q, 3))) {
            return q3Var;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaPkgV8SnapshotInfoStorage", "deleteByWxaPkgPath, delete failure", null);
        return null;
    }

    public final boolean R0(q3 dao) {
        kotlin.jvm.internal.o.g(dao, "dao");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaPkgV8SnapshotInfoStorage", "insertOrReplace, wxaPkgPath: " + dao.field_wxaPkgPath + ", category: " + dao.field_snapshotCategory, null);
        boolean zReplace = replace(dao);
        if (!zReplace) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaPkgV8SnapshotInfoStorage", "insertOrReplace, replace failure", null);
        }
        return zReplace;
    }

    public final List S0(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaPkgV8SnapshotInfoStorage", "selectByBelowVersionAllArch, version: " + i16, null);
        return G0(rawQuery("SELECT * FROM WxaPkgV8SnapshotInfoV3 WHERE wxaPkgVersion < ?", String.valueOf(i16)));
    }

    public final q3 d1(String wxaPkgPath, l3 category) {
        kotlin.jvm.internal.o.g(wxaPkgPath, "wxaPkgPath");
        kotlin.jvm.internal.o.g(category, "category");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaPkgV8SnapshotInfoStorage", "selectByWxaPkgPath, wxaPkgPath: " + wxaPkgPath + ", category: " + category, null);
        q3 q3Var = new q3();
        q3Var.field_arch = f85572d;
        q3Var.field_wxaPkgPath = wxaPkgPath;
        q3Var.field_snapshotCategory = category.f85527d;
        String[] strArr = q3.Q;
        if (get(q3Var, (String[]) Arrays.copyOf(q3.Q, 3))) {
            return q3Var;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaPkgV8SnapshotInfoStorage", "selectByWxaPkgPath, get failure", null);
        return null;
    }
}
