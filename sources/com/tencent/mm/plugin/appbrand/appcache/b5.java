package com.tencent.mm.plugin.appbrand.appcache;

import android.util.Log;
import android.util.Pair;
import com.google.android.gms.dynamite.ProviderConstants;

@cv4.b
/* loaded from: classes8.dex */
public class b5 extends bv4.w implements j11.l0 {

    /* renamed from: h, reason: collision with root package name */
    public static final v55.d1 f71068h = new c5();

    /* renamed from: d, reason: collision with root package name */
    public int f71069d = -1;

    /* renamed from: e, reason: collision with root package name */
    public String f71070e = null;

    /* renamed from: f, reason: collision with root package name */
    public boolean f71071f = false;

    /* renamed from: g, reason: collision with root package name */
    public volatile x7 f71072g;

    public b5(c5 c5Var) {
    }

    public static b5 da() {
        return (b5) f71068h.b();
    }

    public void aa(boolean z16, Runnable runnable) {
        final w8 w8VarW;
        Pair pairA = WxaPkgIntegrityChecker.a(z16, true);
        if (pairA.second != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PkgDownloadService", "checkLibUnbrokenOrDownload, releaseLib:%b, skipLocalDevPack:true, already cached, version:%d", Boolean.valueOf(z16), Integer.valueOf(((WxaPkgWrappingInfo) pairA.second).pkgVersion()));
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        if (pairA.first != u8.APP_BROKEN) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        h7 h7Var = h7.f71173a;
        if (h7.f71175c) {
            WxaCommonLibRecord wxaCommonLibRecordE = h7Var.e(z16);
            if (wxaCommonLibRecordE != null) {
                w8VarW = y6.f(wxaCommonLibRecordE);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.PkgDownloadService", "allowControlLogicByKV fail. stack:" + Log.getStackTraceString(new Throwable()), null);
                w8VarW = null;
            }
        } else {
            w8VarW = com.tencent.mm.plugin.appbrand.app.h9.ga().W("@LibraryAppId", z16 ? 0 : 999, "downloadURL", ProviderConstants.API_COLNAME_FEATURE_VERSION);
        }
        if (w8VarW == null || com.tencent.mm.sdk.platformtools.x8.K0(w8VarW.field_downloadURL)) {
            return;
        }
        d5 d5Var = new d5(this, z16, z16 ? w8VarW.field_version : 0, runnable);
        if (!z16) {
            x7 x7Var = new x7("@LibraryAppId", 999, null, w8VarW.field_downloadURL, new k11.a() { // from class: com.tencent.mm.plugin.appbrand.appcache.b5$$b
                @Override // k11.a
                public final String a() {
                    return "_" + w8VarW.field_versionMd5;
                }
            });
            this.f71072g = x7Var;
            da.ya(x7Var, d5Var);
            if (this.f71071f) {
                return;
            }
            ((rd5.t0) rd5.t0.f344539d).B(new b5$$c());
            return;
        }
        if (this.f71069d > 0 && !com.tencent.mm.sdk.platformtools.x8.K0(this.f71070e)) {
            boolean zA = rg0.j1.a();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PkgDownloadService", "[incremental] lib can be patch, abtest open %b", Boolean.valueOf(zA));
            if (zA) {
                if (WxaPkgIntegrityChecker.b("@LibraryAppId", 0, this.f71069d, null).first == u8.APP_READY) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PkgDownloadService", "[incremental] start incremental lib download", null);
                    y7 y7Var = new y7("@LibraryAppId", this.f71069d, w8VarW.field_version, this.f71070e, d5Var);
                    y7Var.f285566o = null;
                    da.ya(y7Var, d5Var);
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.PkgDownloadService", "[incremental] OldLibPkg[%d] or PatchUrl[%s] Invalid", Integer.valueOf(this.f71069d), this.f71070e);
            }
        }
        da.c("@LibraryAppId", 0, w8VarW.field_version, w8VarW.field_downloadURL, null, d5Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01b1  */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Throwable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void fa(java.lang.String r23, java.lang.String r24, java.lang.String r25, long r26, long r28, int r30) {
        /*
            Method dump skipped, instructions count: 554
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appcache.b5.fa(java.lang.String, java.lang.String, java.lang.String, long, long, int):void");
    }
}
