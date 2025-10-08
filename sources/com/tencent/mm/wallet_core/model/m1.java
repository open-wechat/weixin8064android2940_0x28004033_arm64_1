package com.tencent.mm.wallet_core.model;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class m1 extends ht4.y0 {

    /* renamed from: k, reason: collision with root package name */
    public static final String[] f200582k = {"CREATE TABLE IF NOT EXISTS walletcache ( sid TEXT PRIMARY KEY, type INT, value TEXT )"};

    /* renamed from: l, reason: collision with root package name */
    public static final Object f200583l = new Object();

    /* renamed from: d, reason: collision with root package name */
    public final xu4.a0 f200584d;

    /* renamed from: i, reason: collision with root package name */
    public volatile boolean f200589i;

    /* renamed from: e, reason: collision with root package name */
    public final k1 f200585e = new k1(this, "walletcache", TPReportKeys.LiveExKeys.LIVE_EX_STREAM_ID, 64);

    /* renamed from: f, reason: collision with root package name */
    public HashMap f200586f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    public HashMap f200587g = new HashMap();

    /* renamed from: j, reason: collision with root package name */
    public final Runnable f200590j = new j1(this);

    /* renamed from: h, reason: collision with root package name */
    public final q3 f200588h = new q3("WalletCacheStorage");

    public m1(xu4.a0 a0Var) {
        this.f200584d = a0Var;
    }

    @Override // ht4.y0
    public boolean f() {
        xu4.a0 a0Var = this.f200584d;
        if (a0Var != null && !a0Var.m()) {
            return true;
        }
        Object[] objArr = new Object[1];
        objArr[0] = a0Var == null ? "null" : Boolean.valueOf(a0Var.m());
        m2.s("MicroMsg.WalletCacheStorage", "shouldProcessEvent db is close :%s", objArr);
        return false;
    }

    public void g(boolean z16) {
        synchronized (this) {
            this.f200588h.removeCallbacks(this.f200590j);
            this.f200588h.post(this.f200590j);
            this.f200589i = true;
        }
        m2.j("MicroMsg.WalletCacheStorage", "Posted appendAllToDisk", null);
    }

    public final boolean h(String str, Object obj, boolean z16) {
        if (obj == null && z16) {
            return true;
        }
        if (str.equals("INT") && (obj instanceof Integer)) {
            return true;
        }
        if (str.equals("LONG") && (obj instanceof Long)) {
            return true;
        }
        if (str.equals("STRING") && (obj instanceof String)) {
            return true;
        }
        if (str.equals("BOOLEAN") && (obj instanceof Boolean)) {
            return true;
        }
        if (str.equals("FLOAT") && (obj instanceof Float)) {
            return true;
        }
        if (str.equals("DOUBLE") && (obj instanceof Double)) {
            return true;
        }
        if (obj != null && vs4.c.a()) {
            nh5.a.g("checkType failed, input type and value[" + str + ", " + obj + "] are not match", false);
        }
        if (z16) {
            m2.e("MicroMsg.WalletCacheStorage", "checkType failed, input type and value[%s, %s] are not match", str, obj);
        }
        return false;
    }

    public Object i(y2 y2Var, Object obj) {
        if (y2Var == null) {
            return obj;
        }
        String strName = y2Var.name();
        if (x8.K0(strName)) {
            return obj;
        }
        String[] strArrSplit = strName.split("_");
        String str = strArrSplit[strArrSplit.length - 1];
        if (str.equals("SYNC")) {
            str = strArrSplit[strArrSplit.length - 2];
        }
        String strSubstring = strName.substring(0, strName.lastIndexOf(str) + str.length());
        nh5.a.d("db is null", this.f200584d);
        Object obj2 = this.f200585e.get(strSubstring);
        if (obj2 == null || obj2 == f200583l) {
            obj2 = obj;
        }
        return !h(str, obj2, false) ? obj : obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00a2 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j(com.tencent.mm.storage.y2 r10, java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.wallet_core.model.m1.j(com.tencent.mm.storage.y2, java.lang.Object):void");
    }
}
