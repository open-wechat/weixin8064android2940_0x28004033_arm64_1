package me3;

import android.text.TextUtils;
import com.tencent.mm.plugin.performance.diagnostic.f;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes11.dex */
public class a extends f {

    /* renamed from: l, reason: collision with root package name */
    public final String f304444l;

    /* renamed from: m, reason: collision with root package name */
    public final String f304445m;

    /* renamed from: n, reason: collision with root package name */
    public final String f304446n;

    /* renamed from: o, reason: collision with root package name */
    public final String f304447o;

    /* renamed from: p, reason: collision with root package name */
    public final String f304448p;

    /* renamed from: q, reason: collision with root package name */
    public final String f304449q;

    /* renamed from: r, reason: collision with root package name */
    public final String f304450r;

    /* renamed from: s, reason: collision with root package name */
    public final String f304451s;

    /* renamed from: t, reason: collision with root package name */
    public final String f304452t;

    public a(com.tencent.mm.plugin.performance.diagnostic.d dVar) {
        super(dVar);
        this.f304444l = dVar.b() + ".$hook";
        this.f304445m = dVar.b() + ".$ignore";
        this.f304446n = dVar.b() + ".$stack";
        this.f304447o = dVar.b() + ".$min";
        this.f304448p = dVar.b() + ".$max";
        this.f304449q = dVar.b() + ".$sampling";
        this.f304450r = dVar.b() + ".$extreme";
        this.f304451s = dVar.b() + ".$mmap";
        this.f304452t = dVar.b() + ".$stacklog";
    }

    @Override // com.tencent.mm.plugin.performance.diagnostic.f
    public void a(Map map) {
        String str;
        super.a(map);
        String str2 = this.f304444l;
        String str3 = (String) map.get(str2);
        if (TextUtils.isEmpty(str3)) {
            m2.e("MicroMsg.MemoryHookConfigStg", "ERROR(MemoryHook): hook regex is blank", null);
            return;
        }
        String str4 = this.f304445m;
        String strConcat = (String) map.get(str4);
        String str5 = this.f304446n;
        boolean zEquals = "1".equals(map.get(str5));
        String str6 = this.f304447o;
        int iO = x8.O((String) map.get(str6), 0);
        String str7 = this.f304448p;
        int iO2 = x8.O((String) map.get(str7), 0);
        String str8 = this.f304449q;
        double dF = x8.F((String) map.get(str8), 1.0d);
        String str9 = this.f304450r;
        boolean zEquals2 = "1".equals(map.get(str9));
        String str10 = this.f304451s;
        boolean zEquals3 = "1".equals(map.get(str10));
        String str11 = this.f304452t;
        int iO3 = x8.O((String) map.get(str11), 31457280);
        if (zEquals2) {
            str = str11;
        } else if (strConcat == null) {
            str = str11;
            strConcat = ".*libutils\\.so$;.*libcutils\\.so$;.*libskia\\.so$;.*libbinder.*\\.so$;.*libhwbinder\\.so$;.*libicuuc\\.so$;.*libicui18n\\.so$;.*libart.*\\.so$;.*libandroidfw\\.so$;.*libandroid_runtime\\.so$;.*libjavacore\\.so$;.*libopenjdk.*\\.so$;.*libmemfence\\.so$";
        } else {
            if (TextUtils.isEmpty(strConcat)) {
                str = str11;
            } else {
                str = str11;
                if (!strConcat.endsWith(";")) {
                    strConcat = strConcat.concat(";");
                }
            }
            strConcat = strConcat + ".*libutils\\.so$;.*libcutils\\.so$;.*libskia\\.so$;.*libbinder.*\\.so$;.*libhwbinder\\.so$;.*libicuuc\\.so$;.*libicui18n\\.so$;.*libart.*\\.so$;.*libandroidfw\\.so$;.*libandroid_runtime\\.so$;.*libjavacore\\.so$;.*libopenjdk.*\\.so$;.*libmemfence\\.so$";
        }
        if (iO3 > 524288000) {
            iO3 = 524288000;
        }
        int i16 = iO3 < 0 ? 0 : iO3;
        r4 r4Var = this.f144119a;
        r4Var.A(str2, str3);
        r4Var.A(str4, strConcat);
        r4Var.C(str5, zEquals);
        r4Var.x(str6, iO);
        r4Var.x(str7, iO2);
        if (r4Var.O(str8, Double.valueOf(dF))) {
            if (r4Var.P()) {
                ReentrantReadWriteLock.ReadLock readLock = r4Var.f182471g;
                readLock.lock();
                r4Var.c(r4Var.f182469e);
                r4Var.f182468d.encode(str8, dF);
                readLock.unlock();
            } else {
                r4Var.f182468d.encode(str8, dF);
            }
        }
        r4Var.C(str9, zEquals2);
        r4Var.C(str10, zEquals3);
        r4Var.x(str, i16);
    }

    public double f() {
        r4 r4Var = this.f144119a;
        boolean zP = r4Var.P();
        String str = this.f304449q;
        if (!zP) {
            return r4Var.f182468d.decodeDouble(str, 1.0d);
        }
        ReentrantReadWriteLock.ReadLock readLock = r4Var.f182471g;
        readLock.lock();
        r4Var.c(r4Var.f182469e);
        double dDecodeDouble = r4Var.f182468d.decodeDouble(str, 1.0d);
        readLock.unlock();
        return dDecodeDouble;
    }
}
