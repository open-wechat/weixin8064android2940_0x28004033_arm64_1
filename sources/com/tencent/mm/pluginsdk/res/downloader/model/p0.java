package com.tencent.mm.pluginsdk.res.downloader.model;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.z2;
import java.io.File;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;

/* loaded from: classes8.dex */
public class p0 extends ht4.l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f179397e = {ht4.l0.getCreateSQLs(n0.N1, "ResDownloaderRecordTable")};

    /* renamed from: f, reason: collision with root package name */
    public static final String f179398f = z2.f184811a + rj.k.g(String.format(Locale.ENGLISH, "mm%d", Integer.MIN_VALUE).getBytes()) + "/";

    /* renamed from: g, reason: collision with root package name */
    public static final HashMap f179399g;

    /* renamed from: d, reason: collision with root package name */
    public final xu4.a0 f179400d;

    static {
        HashMap map = new HashMap();
        f179399g = map;
        map.put(-1009758133, new o0());
        Iterator it = m0.a().iterator();
        while (it.hasNext()) {
            ((o) it.next()).getClass();
        }
    }

    public p0(xu4.a0 a0Var) {
        super(a0Var, n0.N1, "ResDownloaderRecordTable", null);
        new HashMap();
        this.f179400d = a0Var;
        Iterator it = m0.a().iterator();
        while (it.hasNext()) {
            ((o) it.next()).getClass();
        }
    }

    public final n0 G0(String str) {
        if (x8.K0(str)) {
            m2.e("MicroMsg.ResDownloaderStorage", "query with null or nil urlKey, return null", null);
            return null;
        }
        n0 n0Var = new n0();
        n0Var.field_urlKey_hashcode = str.hashCode();
        try {
            if (super.get(n0Var, "urlKey_hashcode")) {
                return n0Var;
            }
            return null;
        } catch (SQLiteException | com.tencent.wcdb.database.SQLiteException e16) {
            Object[] objArr = new Object[4];
            objArr[0] = str;
            xu4.a0 a0Var = this.f179400d;
            objArr[1] = Boolean.valueOf(a0Var == null || !a0Var.z());
            objArr[2] = Boolean.valueOf(new File(f179398f + "EnResDown.db").exists());
            objArr[3] = e16;
            m2.e("MicroMsg.ResDownloaderStorage", "query with urlKey[%s], db.isClose[%s], dbFile.exists[%b], e=%s", objArr);
            return null;
        }
    }

    public final List O0(String str) {
        try {
            Cursor cursorL = this.f179400d.l("ResDownloaderRecordTable", null, String.format(Locale.ENGLISH, "%s like ?", "urlKey"), new String[]{str}, null, null, null);
            if (cursorL != null) {
                try {
                    if (!cursorL.isClosed() && cursorL.moveToFirst()) {
                        LinkedList linkedList = new LinkedList();
                        do {
                            n0 n0Var = new n0();
                            n0Var.convertFrom(cursorL);
                            linkedList.add(n0Var);
                        } while (cursorL.moveToNext());
                        cursorL.close();
                        return linkedList;
                    }
                } finally {
                }
            }
            List listEmptyList = Collections.emptyList();
            if (cursorL != null) {
                cursorL.close();
            }
            return listEmptyList;
        } catch (Exception e16) {
            m2.e("MicroMsg.ResDownloaderStorage", "queryForKeyLike with clause(%s), get exception:%s", str, e16);
            return Collections.emptyList();
        }
    }

    public final boolean R0(n0 n0Var) {
        if (x8.K0(n0Var.field_urlKey)) {
            return false;
        }
        n0Var.field_urlKey_hashcode = n0Var.field_urlKey.hashCode();
        try {
            return super.update(n0Var, "urlKey_hashcode");
        } catch (SQLiteException | com.tencent.wcdb.database.SQLiteException e16) {
            Object[] objArr = new Object[4];
            objArr[0] = n0Var.field_urlKey;
            xu4.a0 a0Var = this.f179400d;
            objArr[1] = Boolean.valueOf(a0Var == null || !a0Var.z());
            objArr[2] = Boolean.valueOf(new File(f179398f + "EnResDown.db").exists());
            objArr[3] = e16;
            m2.e("MicroMsg.ResDownloaderStorage", "update with urlKey[%s], db.isClose[%b], dbFile.exists[%b], e=%s", objArr);
            return false;
        }
    }

    public final boolean e(String str) {
        if (x8.K0(str)) {
            m2.e("MicroMsg.ResDownloaderStorage", "delete with null or nil urlKey, return false", null);
            return false;
        }
        n0 n0Var = new n0();
        n0Var.field_urlKey_hashcode = str.hashCode();
        return super.delete(n0Var, "urlKey_hashcode");
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: x0, reason: merged with bridge method [inline-methods] */
    public final boolean insert(n0 n0Var) {
        if (x8.K0(n0Var.field_urlKey)) {
            return false;
        }
        n0Var.field_urlKey_hashcode = n0Var.field_urlKey.hashCode();
        try {
            return super.insert(n0Var);
        } catch (SQLiteException | com.tencent.wcdb.database.SQLiteException e16) {
            Object[] objArr = new Object[4];
            objArr[0] = n0Var.field_urlKey;
            xu4.a0 a0Var = this.f179400d;
            objArr[1] = Boolean.valueOf(a0Var == null || !a0Var.z());
            objArr[2] = Boolean.valueOf(new File(f179398f + "EnResDown.db").exists());
            objArr[3] = e16;
            m2.e("MicroMsg.ResDownloaderStorage", "insert with urlKey[%s], db.isClose[%b], dbFile.exists[%b], e=%s", objArr);
            return false;
        }
    }
}
