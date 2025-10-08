package com.tencent.mm.plugin.sns.waid;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Binder;
import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import d14.b;
import d14.c;
import d14.d;
import d14.e;
import d14.f;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes4.dex */
public class WaidProvider extends ContentProvider {

    /* renamed from: i, reason: collision with root package name */
    public static final String f161845i = a3.f181961b + ".ad.waid";

    /* renamed from: m, reason: collision with root package name */
    public static final String[] f161846m = {"pkg", "appWaid", "errCode"};

    /* renamed from: e, reason: collision with root package name */
    public long f161848e;

    /* renamed from: d, reason: collision with root package name */
    public final UriMatcher f161847d = new UriMatcher(-1);

    /* renamed from: f, reason: collision with root package name */
    public int f161849f = 0;

    /* renamed from: g, reason: collision with root package name */
    public final Object f161850g = new Object();

    /* renamed from: h, reason: collision with root package name */
    public volatile boolean f161851h = false;

    public final MatrixCursor a(String str, String str2, int i16) {
        SnsMethodCalculate.markStartTimeMs("buildRetCursor", "com.tencent.mm.plugin.sns.waid.WaidProvider");
        MatrixCursor matrixCursor = new MatrixCursor(f161846m, 1);
        MatrixCursor.RowBuilder rowBuilderNewRow = matrixCursor.newRow();
        rowBuilderNewRow.add("pkg", str);
        rowBuilderNewRow.add("appWaid", str2);
        rowBuilderNewRow.add("errCode", Integer.valueOf(i16));
        SnsMethodCalculate.markEndTimeMs("buildRetCursor", "com.tencent.mm.plugin.sns.waid.WaidProvider");
        return matrixCursor;
    }

    public synchronized boolean b(PInt pInt) {
        SnsMethodCalculate.markStartTimeMs("checkWXEnv", "com.tencent.mm.plugin.sns.waid.WaidProvider");
        m2.j("ad.waid.WaidProvider", "checkWXEnv start, isInitDone=" + c.j() + ", mIsWxEnvCheckEnd=" + this.f161851h, null);
        if (c.j()) {
            this.f161851h = true;
            SnsMethodCalculate.markEndTimeMs("checkWXEnv", "com.tencent.mm.plugin.sns.waid.WaidProvider");
            return true;
        }
        this.f161851h = false;
        pInt.value = 1;
        new e(this).start();
        m2.j("ad.waid.WaidProvider", "begin wait", null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (!this.f161851h) {
            synchronized (this.f161850g) {
                try {
                    try {
                        this.f161850g.wait();
                    } catch (Exception e16) {
                        m2.e("ad.waid.WaidProvider", "wait exp=" + e16.toString(), null);
                    }
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("checkWXEnv", "com.tencent.mm.plugin.sns.waid.WaidProvider");
                    throw th6;
                }
            }
        }
        m2.j("ad.waid.WaidProvider", "after wait, timeCost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + ", fromOnCreate=" + (System.currentTimeMillis() - this.f161848e) + ", waitIdx=" + this.f161849f, null);
        this.f161849f = this.f161849f + 1;
        if (c.j()) {
            m2.j("ad.waid.WaidProvider", "checkWXEnv succ", null);
            SnsMethodCalculate.markEndTimeMs("checkWXEnv", "com.tencent.mm.plugin.sns.waid.WaidProvider");
            return true;
        }
        this.f161851h = false;
        m2.e("ad.waid.WaidProvider", "checkWXEnv expired", null);
        SnsMethodCalculate.markEndTimeMs("checkWXEnv", "com.tencent.mm.plugin.sns.waid.WaidProvider");
        return false;
    }

    public d c() {
        SnsMethodCalculate.markStartTimeMs("getCallingPkg", "com.tencent.mm.plugin.sns.waid.WaidProvider");
        d dVar = new d();
        try {
            dVar.f207466a = getCallingPackage();
        } catch (Throwable th6) {
            m2.e("ad.waid.WaidProvider", "getCallingPkg exp=" + th6.toString(), null);
        }
        try {
            dVar.f207467b = getContext().getPackageManager().getPackagesForUid(Binder.getCallingUid());
        } catch (Throwable th7) {
            m2.e("ad.waid.WaidProvider", "getCallingUid exp=" + th7.toString(), null);
        }
        String[] strArr = dVar.f207467b;
        if (strArr == null || strArr.length <= 0) {
            dVar.f207468c = 5;
            dVar.f207469d = dVar.f207466a;
            SnsMethodCalculate.markEndTimeMs("getCallingPkg", "com.tencent.mm.plugin.sns.waid.WaidProvider");
            return dVar;
        }
        if (TextUtils.isEmpty(dVar.f207466a)) {
            dVar.f207468c = 1;
            dVar.f207469d = dVar.f207467b[0];
            SnsMethodCalculate.markEndTimeMs("getCallingPkg", "com.tencent.mm.plugin.sns.waid.WaidProvider");
            return dVar;
        }
        for (String str : dVar.f207467b) {
            if (dVar.f207466a.equals(str)) {
                if (dVar.f207467b.length > 1) {
                    dVar.f207468c = 2;
                } else {
                    dVar.f207468c = 3;
                }
                dVar.f207469d = str;
                SnsMethodCalculate.markEndTimeMs("getCallingPkg", "com.tencent.mm.plugin.sns.waid.WaidProvider");
                return dVar;
            }
        }
        dVar.f207468c = 4;
        dVar.f207469d = dVar.f207467b[0];
        SnsMethodCalculate.markEndTimeMs("getCallingPkg", "com.tencent.mm.plugin.sns.waid.WaidProvider");
        return dVar;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        SnsMethodCalculate.markStartTimeMs("delete", "com.tencent.mm.plugin.sns.waid.WaidProvider");
        SnsMethodCalculate.markEndTimeMs("delete", "com.tencent.mm.plugin.sns.waid.WaidProvider");
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.waid.WaidProvider");
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.waid.WaidProvider");
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        SnsMethodCalculate.markStartTimeMs("insert", "com.tencent.mm.plugin.sns.waid.WaidProvider");
        SnsMethodCalculate.markEndTimeMs("insert", "com.tencent.mm.plugin.sns.waid.WaidProvider");
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.waid.WaidProvider");
        this.f161847d.addURI(f161845i, "appWaid", 1);
        this.f161848e = System.currentTimeMillis();
        b bVar = new b();
        SnsMethodCalculate.markStartTimeMs("startInit", "com.tencent.mm.plugin.sns.waid.InitTaskMgr");
        try {
            m2.j("InitTaskMgr", "start", null);
            ArrayList arrayList = bVar.f207462a;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                bVar.f207464c.post((Runnable) it.next());
            }
            arrayList.clear();
            bVar.f207463b.quitSafely();
        } catch (Exception e16) {
            m2.e("InitTaskMgr", "startInit exp=" + e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("startInit", "com.tencent.mm.plugin.sns.waid.InitTaskMgr");
        m2.j("ad.waid.WaidProvider", "onCreate, this.hash=" + hashCode(), null);
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.waid.WaidProvider");
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        MatrixCursor matrixCursorA;
        String strTrim;
        String str3;
        String strB;
        int i16;
        int i17;
        SnsMethodCalculate.markStartTimeMs("query", "com.tencent.mm.plugin.sns.waid.WaidProvider");
        SnsMethodCalculate.markStartTimeMs("handleQuery", "com.tencent.mm.plugin.sns.waid.WaidProvider");
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            d dVarC = c();
            if (strArr2 == null || strArr2.length <= 0) {
                strTrim = "";
            } else {
                String str4 = strArr2[0];
                boolean z16 = x8.f182599a;
                if (str4 == null) {
                    str4 = "";
                }
                strTrim = str4.trim();
            }
            m2.j("ad.waid.WaidProvider", "handleQuery queryPkg=" + strTrim + ", callingPkg=" + dVarC.f207469d + ", thread.hash=" + Thread.currentThread().hashCode(), null);
            PInt pInt = new PInt();
            if (b(pInt)) {
                if (TextUtils.isEmpty(dVarC.f207469d)) {
                    m2.e("ad.waid.WaidProvider", "handleQuery callingPkg empty", null);
                    strB = "";
                    str3 = strB;
                    i16 = 1;
                } else {
                    if (!c.h()) {
                        m2.e("ad.waid.WaidProvider", "handleQuery isExptWaidEnable==false", null);
                        i17 = 2;
                    } else if (this.f161847d.match(uri) != 1) {
                        m2.e("ad.waid.WaidProvider", "handleQuery uriMatch failed", null);
                        i17 = 3;
                    } else {
                        str3 = TextUtils.isEmpty(strTrim) ? dVarC.f207469d : strTrim;
                        SnsMethodCalculate.markStartTimeMs("isInWhiteList", "com.tencent.mm.plugin.sns.waid.WaidHelper");
                        SnsMethodCalculate.markEndTimeMs("isInWhiteList", "com.tencent.mm.plugin.sns.waid.WaidHelper");
                        if (dVarC.f207469d.equals(str3)) {
                            SnsMethodCalculate.markStartTimeMs("getAppWaidForThirdApp", "com.tencent.mm.plugin.sns.waid.WaidHelper");
                            strB = c.b(str3);
                            SnsMethodCalculate.markEndTimeMs("getAppWaidForThirdApp", "com.tencent.mm.plugin.sns.waid.WaidHelper");
                            m2.j("ad.waid.WaidProvider", "handleQuery, appWaid=" + strB, null);
                            i16 = TextUtils.isEmpty(strB) ? 5 : 0;
                        } else {
                            m2.e("ad.waid.WaidProvider", "handleQuery queryPkg!=callingPkg, queryPkg=" + str3 + ", callingPkg=" + dVarC.f207469d, null);
                            i16 = 4;
                            strB = "";
                        }
                    }
                    i16 = i17;
                    strB = "";
                    str3 = strB;
                }
                f.d(dVarC.f207469d, dVarC.f207468c, strTrim, i16, pInt.value, (int) (System.currentTimeMillis() - jCurrentTimeMillis));
                f.c(dVarC, strTrim);
                boolean z17 = x8.f182599a;
                if (strB == null) {
                    strB = "";
                }
                matrixCursorA = a(str3, strB, i16);
                SnsMethodCalculate.markEndTimeMs("handleQuery", "com.tencent.mm.plugin.sns.waid.WaidProvider");
            } else {
                m2.e("ad.waid.WaidProvider", "checkWXEnv failed", null);
                matrixCursorA = a("", "", -1);
                SnsMethodCalculate.markEndTimeMs("handleQuery", "com.tencent.mm.plugin.sns.waid.WaidProvider");
            }
        } catch (Throwable th6) {
            m2.e("ad.waid.WaidProvider", "handleQuery exp=" + th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("handleQuery", "com.tencent.mm.plugin.sns.waid.WaidProvider");
            matrixCursorA = null;
        }
        SnsMethodCalculate.markEndTimeMs("query", "com.tencent.mm.plugin.sns.waid.WaidProvider");
        return matrixCursorA;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        SnsMethodCalculate.markStartTimeMs("update", "com.tencent.mm.plugin.sns.waid.WaidProvider");
        SnsMethodCalculate.markEndTimeMs("update", "com.tencent.mm.plugin.sns.waid.WaidProvider");
        return 0;
    }
}
