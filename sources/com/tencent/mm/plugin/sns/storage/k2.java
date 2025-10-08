package com.tencent.mm.plugin.sns.storage;

import android.content.ContentValues;
import android.database.Cursor;
import android.os.Looper;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public class k2 implements ht4.i0 {

    /* renamed from: b, reason: collision with root package name */
    public static ConcurrentHashMap f156311b;

    /* renamed from: a, reason: collision with root package name */
    public final ht4.i0 f156312a;

    public k2(ht4.i0 i0Var) {
        this.f156312a = i0Var;
        if (x8.O(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_sns_sql_trace_switch, "0", true), 0) > 0) {
            f156311b = new ConcurrentHashMap();
        }
    }

    @Override // ht4.i0
    public Cursor a(String str, String[] strArr, int i16) {
        SnsMethodCalculate.markStartTimeMs("rawQuery", "com.tencent.mm.plugin.sns.storage.SnsSqliteDB");
        ConcurrentHashMap concurrentHashMap = f156311b;
        if (concurrentHashMap != null) {
            Integer numValueOf = Integer.valueOf(str.hashCode());
            boolean z16 = x8.f182599a;
            concurrentHashMap.put(numValueOf, new j2(this, c4.b(true), Looper.getMainLooper() == Looper.myLooper()));
        }
        Cursor cursorA = this.f156312a.a(str, strArr, i16);
        SnsMethodCalculate.markEndTimeMs("rawQuery", "com.tencent.mm.plugin.sns.storage.SnsSqliteDB");
        return cursorA;
    }

    @Override // ht4.i0
    public long b(long j16) {
        SnsMethodCalculate.markStartTimeMs("beginTransaction", "com.tencent.mm.plugin.sns.storage.SnsSqliteDB");
        long jB = this.f156312a.b(j16);
        SnsMethodCalculate.markEndTimeMs("beginTransaction", "com.tencent.mm.plugin.sns.storage.SnsSqliteDB");
        return jB;
    }

    @Override // ht4.i0
    public long c(String str, String str2, ContentValues contentValues) {
        SnsMethodCalculate.markStartTimeMs("insert", "com.tencent.mm.plugin.sns.storage.SnsSqliteDB");
        long jC = this.f156312a.c(str, str2, contentValues);
        SnsMethodCalculate.markEndTimeMs("insert", "com.tencent.mm.plugin.sns.storage.SnsSqliteDB");
        return jC;
    }

    @Override // ht4.i0
    public void close() {
        SnsMethodCalculate.markStartTimeMs("close", "com.tencent.mm.plugin.sns.storage.SnsSqliteDB");
        this.f156312a.close();
        SnsMethodCalculate.markEndTimeMs("close", "com.tencent.mm.plugin.sns.storage.SnsSqliteDB");
    }

    @Override // ht4.i0
    public long d(String str, String str2, ContentValues contentValues) {
        SnsMethodCalculate.markStartTimeMs("replace", "com.tencent.mm.plugin.sns.storage.SnsSqliteDB");
        long jD = this.f156312a.d(str, str2, contentValues);
        SnsMethodCalculate.markEndTimeMs("replace", "com.tencent.mm.plugin.sns.storage.SnsSqliteDB");
        return jD;
    }

    @Override // ht4.i0
    public int delete(String str, String str2, String[] strArr) {
        SnsMethodCalculate.markStartTimeMs("delete", "com.tencent.mm.plugin.sns.storage.SnsSqliteDB");
        int iDelete = this.f156312a.delete(str, str2, strArr);
        SnsMethodCalculate.markEndTimeMs("delete", "com.tencent.mm.plugin.sns.storage.SnsSqliteDB");
        return iDelete;
    }

    @Override // ht4.i0
    public int e(String str, ContentValues contentValues, String str2, String[] strArr) {
        SnsMethodCalculate.markStartTimeMs("update", "com.tencent.mm.plugin.sns.storage.SnsSqliteDB");
        int iE = this.f156312a.e(str, contentValues, str2, strArr);
        SnsMethodCalculate.markEndTimeMs("update", "com.tencent.mm.plugin.sns.storage.SnsSqliteDB");
        return iE;
    }

    @Override // ht4.i0
    public Cursor f(String str, String[] strArr) {
        SnsMethodCalculate.markStartTimeMs("rawQueryWithCancel", "com.tencent.mm.plugin.sns.storage.SnsSqliteDB");
        Cursor cursorF = this.f156312a.f(str, strArr);
        SnsMethodCalculate.markEndTimeMs("rawQueryWithCancel", "com.tencent.mm.plugin.sns.storage.SnsSqliteDB");
        return cursorF;
    }

    @Override // ht4.i0
    public long g(String str, String str2, ContentValues contentValues) {
        SnsMethodCalculate.markStartTimeMs("insertOrThrow", "com.tencent.mm.plugin.sns.storage.SnsSqliteDB");
        long jG = this.f156312a.g(str, str2, contentValues);
        SnsMethodCalculate.markEndTimeMs("insertOrThrow", "com.tencent.mm.plugin.sns.storage.SnsSqliteDB");
        return jG;
    }

    @Override // ht4.i0
    public int h(long j16) {
        SnsMethodCalculate.markStartTimeMs("endTransaction", "com.tencent.mm.plugin.sns.storage.SnsSqliteDB");
        int iH = this.f156312a.h(j16);
        SnsMethodCalculate.markEndTimeMs("endTransaction", "com.tencent.mm.plugin.sns.storage.SnsSqliteDB");
        return iH;
    }

    @Override // ht4.i0
    public boolean i(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("execSQL", "com.tencent.mm.plugin.sns.storage.SnsSqliteDB");
        ConcurrentHashMap concurrentHashMap = f156311b;
        if (concurrentHashMap != null) {
            Integer numValueOf = Integer.valueOf(str2.hashCode());
            boolean z16 = x8.f182599a;
            concurrentHashMap.put(numValueOf, new j2(this, c4.b(true), Looper.getMainLooper() == Looper.myLooper()));
        }
        boolean zI = this.f156312a.i(str, str2);
        SnsMethodCalculate.markEndTimeMs("execSQL", "com.tencent.mm.plugin.sns.storage.SnsSqliteDB");
        return zI;
    }

    @Override // ht4.i0
    public Cursor j(String str, String[] strArr) {
        SnsMethodCalculate.markStartTimeMs("rawQuery", "com.tencent.mm.plugin.sns.storage.SnsSqliteDB");
        ConcurrentHashMap concurrentHashMap = f156311b;
        if (concurrentHashMap != null) {
            Integer numValueOf = Integer.valueOf(str.hashCode());
            boolean z16 = x8.f182599a;
            concurrentHashMap.put(numValueOf, new j2(this, c4.b(true), Looper.getMainLooper() == Looper.myLooper()));
        }
        Cursor cursorJ = this.f156312a.j(str, strArr);
        SnsMethodCalculate.markEndTimeMs("rawQuery", "com.tencent.mm.plugin.sns.storage.SnsSqliteDB");
        return cursorJ;
    }

    @Override // ht4.i0
    public Cursor k(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, int i16) {
        SnsMethodCalculate.markStartTimeMs("query", "com.tencent.mm.plugin.sns.storage.SnsSqliteDB");
        Cursor cursorK = this.f156312a.k(str, strArr, str2, strArr2, str3, str4, str5, i16);
        SnsMethodCalculate.markEndTimeMs("query", "com.tencent.mm.plugin.sns.storage.SnsSqliteDB");
        return cursorK;
    }

    @Override // ht4.i0
    public Cursor l(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
        SnsMethodCalculate.markStartTimeMs("query", "com.tencent.mm.plugin.sns.storage.SnsSqliteDB");
        Cursor cursorL = this.f156312a.l(str, strArr, str2, strArr2, str3, str4, str5);
        SnsMethodCalculate.markEndTimeMs("query", "com.tencent.mm.plugin.sns.storage.SnsSqliteDB");
        return cursorL;
    }

    @Override // ht4.i0
    public boolean m() {
        SnsMethodCalculate.markStartTimeMs("isClose", "com.tencent.mm.plugin.sns.storage.SnsSqliteDB");
        boolean zM = this.f156312a.m();
        SnsMethodCalculate.markEndTimeMs("isClose", "com.tencent.mm.plugin.sns.storage.SnsSqliteDB");
        return zM;
    }
}
