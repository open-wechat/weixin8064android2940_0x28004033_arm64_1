package com.tencent.mm.plugin.appbrand.appcache;

import android.os.SystemClock;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import java.io.InputStream;
import java.util.Objects;

/* loaded from: classes8.dex */
public abstract class AbsReader implements ICommLibReader {

    /* renamed from: d */
    public volatile String f71005d;

    /* renamed from: e */
    public volatile String f71006e;

    /* renamed from: f */
    public volatile String f71007f;

    /* renamed from: g */
    public volatile lf0.g f71008g;

    /* renamed from: h */
    public volatile wd.e f71009h;

    public final synchronized wd.e M1() {
        if (this.f71009h == null) {
            this.f71009h = wd.d.a(Uc("expt"), Uc("exptNeedParams"));
            if (this.f71009h == null) {
                this.f71009h = new wd.e(null);
            }
        }
        return this.f71009h;
    }

    public final lf0.g P1() {
        if (this.f71008g == null) {
            synchronized (this) {
                if (this.f71008g == null) {
                    String strN = n("WAVersion.json");
                    if (TextUtils.isEmpty(strN)) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.AbsReader", "getVersionMetaJson EMPTY WAVersion.json, info=%s", getF85410d());
                    }
                    try {
                        this.f71008g = TextUtils.isEmpty(strN) ? new lf0.g() : new lf0.g(strN);
                    } catch (lf0.f e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrand.AbsReader", e16, "parse WAVersion.json[%s] ", strN);
                        return new lf0.g();
                    }
                }
            }
        }
        return this.f71008g;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader
    public final String S6() {
        Z0();
        return this.f71006e;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader
    public final String Uc(String str) {
        lf0.g gVarB;
        if (TextUtils.isEmpty(str) || (gVarB = P1().b("features")) == null) {
            return null;
        }
        return gVarB.optString(str, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x004a  */
    @Override // com.tencent.mm.plugin.appbrand.appcache.t3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String Z0() {
        /*
            r9 = this;
            java.lang.String r0 = "MicroMsg.AppBrand.AbsReader"
            java.lang.String r1 = ""
            java.lang.String r2 = r9.f71005d
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto L61
            r2 = 0
            lf0.g r3 = r9.P1()     // Catch: java.lang.Exception -> L3d
            java.lang.String r4 = "version"
            java.lang.String r4 = r3.getString(r4)     // Catch: java.lang.Exception -> L3d
            java.lang.String r5 = "updateTime"
            java.lang.String r3 = r3.getString(r5)     // Catch: java.lang.Exception -> L3a
            java.lang.String r5 = "AbsReader version parsed wx.version[%s | %s] intVersion[%d]"
            r6 = 3
            java.lang.Object[] r6 = new java.lang.Object[r6]     // Catch: java.lang.Exception -> L38
            r6[r2] = r4     // Catch: java.lang.Exception -> L38
            r7 = 1
            r6[r7] = r3     // Catch: java.lang.Exception -> L38
            int r7 = r9.i()     // Catch: java.lang.Exception -> L38
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Exception -> L38
            r8 = 2
            r6[r8] = r7     // Catch: java.lang.Exception -> L38
            com.tencent.mm.sdk.platformtools.m2.j(r0, r5, r6)     // Catch: java.lang.Exception -> L38
            goto L47
        L38:
            r5 = move-exception
            goto L40
        L3a:
            r5 = move-exception
            r3 = r1
            goto L40
        L3d:
            r5 = move-exception
            r3 = r1
            r4 = r3
        L40:
            java.lang.String r6 = "get WAVersion.json failed."
            java.lang.Object[] r2 = new java.lang.Object[r2]
            com.tencent.mm.sdk.platformtools.m2.n(r0, r5, r6, r2)
        L47:
            if (r4 != 0) goto L4a
            goto L4b
        L4a:
            r1 = r4
        L4b:
            r9.f71005d = r1
            r9.f71006e = r3
            java.util.Locale r0 = java.util.Locale.US
            java.lang.String r1 = r9.f71005d
            java.lang.String r2 = r9.f71006e
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2}
            java.lang.String r2 = "%s (%s)"
            java.lang.String r0 = java.lang.String.format(r0, r2, r1)
            r9.f71007f = r0
        L61:
            java.lang.String r0 = r9.f71005d
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appcache.AbsReader.Z0():java.lang.String");
    }

    @Override // java.lang.Comparable
    /* renamed from: b */
    public final int compareTo(ICommLibReader iCommLibReader) {
        if (iCommLibReader == null) {
            return -1;
        }
        if (iCommLibReader.getClass() == getClass() && iCommLibReader.i() > 0 && iCommLibReader.i() == i()) {
            return 0;
        }
        return c1().compareTo(iCommLibReader.c1());
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.t3
    public final String c1() {
        Z0();
        String str = this.f71007f;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        return str == null ? "" : str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && compareTo((ICommLibReader) obj) == 0;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(i()), c1());
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.t3
    public final int i() {
        return getF85410d().pkgVersion();
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.t3
    public final String n(String str) {
        InputStream inputStreamA = a(str);
        if (inputStreamA == null) {
            return null;
        }
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        SystemClock.elapsedRealtime();
        String strD = zc1.h.d(inputStreamA);
        com.tencent.mm.sdk.platformtools.x8.v1(inputStreamA);
        SystemClock.elapsedRealtime();
        return strD;
    }
}
