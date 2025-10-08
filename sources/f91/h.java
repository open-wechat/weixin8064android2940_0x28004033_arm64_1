package f91;

import android.util.Pair;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.appcache.ModulePkgInfo;
import com.tencent.mm.plugin.appbrand.appcache.m5;
import com.tencent.mm.plugin.appbrand.appcache.n8;
import com.tencent.mm.plugin.appbrand.appcache.pb;
import com.tencent.mm.plugin.appbrand.appcache.predownload.k1;
import com.tencent.mm.plugin.appbrand.appcache.w8;
import com.tencent.mm.plugin.appbrand.service.r5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import h21.w0;
import java.util.Iterator;
import java.util.List;
import ph5.b0;

@cv4.b(dependencies = {h9.class})
/* loaded from: classes8.dex */
public final class h extends bv4.w implements g91.f {

    /* renamed from: d, reason: collision with root package name */
    public static final h f227468d = new h();

    /* JADX WARN: Removed duplicated region for block: B:16:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final g91.e aa(f91.h r2, wq4.l53 r3) {
        /*
            r2.getClass()
            g91.e r2 = new g91.e
            r2.<init>()
            wq4.af5 r0 = r3.f403757n
            java.lang.String r1 = r0.f394743d
            r2.f406916d = r1
            java.lang.String r1 = r0.f394745f
            if (r1 != 0) goto L14
            java.lang.String r1 = ""
        L14:
            r2.f406917e = r1
            int r0 = r0.f394746g
            r2.f406918f = r0
            int r0 = r3.f403754h
            r2.f406919g = r0
            boolean r0 = r3.f403756m
            if (r0 == 0) goto L37
            java.lang.String r0 = r3.f403759p
            if (r0 == 0) goto L2f
            int r0 = r0.length()
            if (r0 != 0) goto L2d
            goto L2f
        L2d:
            r0 = 0
            goto L30
        L2f:
            r0 = 1
        L30:
            if (r0 != 0) goto L37
            java.lang.String r0 = r3.f403759p
            r2.f236843h = r0
            goto L3b
        L37:
            java.lang.String r0 = r3.f403752f
            r2.f236843h = r0
        L3b:
            java.lang.String r0 = r3.f403751e
            r2.f236844i = r0
            int r3 = r3.f403753g
            long r0 = (long) r3
            r2.f236845m = r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: f91.h.aa(f91.h, wq4.l53):g91.e");
    }

    public void da(List list) {
        String strA;
        String string;
        boolean z16;
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            kotlin.jvm.internal.o.g(pair, "<this>");
            g91.e eVar = (g91.e) pair.first;
            String str = (String) pair.second;
            if (eVar != null) {
                String str2 = eVar.f406916d;
                if (!(str2 == null || str2.length() == 0)) {
                    String str3 = eVar.f236843h;
                    if (!(str3 == null || str3.length() == 0)) {
                        if (str != null && w6.k(str)) {
                            String str4 = eVar.f406916d;
                            String str5 = eVar.f406917e;
                            int i16 = eVar.f406918f;
                            if (i16 == 0) {
                                strA = "";
                            } else if (i16 == 6) {
                                strA = ModulePkgInfo.PLUGIN_CODE;
                            } else if (i16 == 12) {
                                strA = ModulePkgInfo.MODULE_WITHOUT_PLUGIN_CODE;
                            } else if (i16 == 13) {
                                strA = m5.a(str5) + "$__WITHOUT_PLUGINCODE__";
                            } else if (i16 == 22) {
                                strA = ModulePkgInfo.MODULE_WITHOUT_MULTI_PLUGIN_CODE;
                            } else if (i16 != 23) {
                                strA = m5.a(str5);
                            } else {
                                strA = m5.a(str5) + "$__WITHOUT_MULTI_PLUGINCODE__";
                            }
                            if (x8.K0(null)) {
                                StringBuilder sb6 = new StringBuilder();
                                sb6.append(str4);
                                sb6.append(x8.K0(strA) ? "" : "$" + strA);
                                string = sb6.toString();
                            } else {
                                string = null;
                            }
                            kotlin.jvm.internal.o.f(string, "toString(...)");
                            w8 w8VarC = h9.ga().C(string, eVar.f406919g, 0, "versionMd5", "NewMd5");
                            if (w8VarC != null) {
                                String strF = n8.f(string, eVar.f406919g);
                                kotlin.jvm.internal.o.d(str);
                                String strCalcFileMD5 = CdnLogic.calcFileMD5(w6.i(str, false));
                                boolean zB = pb.b(str);
                                if (zB) {
                                    if (!kotlin.jvm.internal.o.b(strCalcFileMD5, eVar.f236843h)) {
                                        m2.e("MicroMsg.AppBrandLaunchDataPrefetchExportServiceImpl", "WxaPkg path from OpenSdk rejected zstd file checksum invalid appId[" + eVar.f406916d + "] key[" + eVar.f406917e + "] type[" + eVar.f406918f + "] version[" + eVar.f406919g + "] fileMD5[" + strCalcFileMD5 + ']', null);
                                    } else if (pb.a(str, strF)) {
                                        kotlin.jvm.internal.o.d(strF);
                                        String strCalcFileMD52 = CdnLogic.calcFileMD5(w6.i(strF, false));
                                        String[] strArr = {w8VarC.field_versionMd5, w8VarC.field_NewMd5};
                                        for (int i17 = 0; i17 < 2; i17++) {
                                            String str6 = strArr[i17];
                                            if (!(str6 == null || str6.length() == 0) && kotlin.jvm.internal.o.b(str6, strCalcFileMD52)) {
                                                z16 = true;
                                                break;
                                            }
                                        }
                                    } else {
                                        m2.e("MicroMsg.AppBrandLaunchDataPrefetchExportServiceImpl", "WxaPkg path from OpenSdk rejected zstd uncompress failed appId[" + eVar.f406916d + "] key[" + eVar.f406917e + "] type[" + eVar.f406918f + "] version[" + eVar.f406919g + "] fileMD5[" + strCalcFileMD5 + ']', null);
                                    }
                                    z16 = false;
                                } else {
                                    String[] strArr2 = {w8VarC.field_versionMd5, w8VarC.field_NewMd5};
                                    for (int i18 = 0; i18 < 2; i18++) {
                                        String str7 = strArr2[i18];
                                        if (!(str7 == null || str7.length() == 0) && kotlin.jvm.internal.o.b(str7, strCalcFileMD5)) {
                                            z16 = true;
                                            break;
                                        }
                                    }
                                    z16 = false;
                                }
                                if (z16) {
                                    if (!zB) {
                                        w6.x(str, strF);
                                    }
                                    h9.ga().H(string, 0, eVar.f406919g, strF);
                                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                                    if (vs4.c.a()) {
                                        ah0.v.V(new a(eVar, zB));
                                    }
                                    m2.j("MicroMsg.AppBrandLaunchDataPrefetchExportServiceImpl", "WxaPkg path from OpenSdk accepted appId[" + eVar.f406916d + "] key[" + eVar.f406917e + "] type[" + eVar.f406918f + "] version[" + eVar.f406919g + "] fileMD5[" + strCalcFileMD5 + "] zstd?[" + zB + ']', null);
                                } else {
                                    m2.e("MicroMsg.AppBrandLaunchDataPrefetchExportServiceImpl", "WxaPkg path from OpenSdk rejected appId[" + eVar.f406916d + "] key[" + eVar.f406917e + "] type[" + eVar.f406918f + "] version[" + eVar.f406919g + "] fileMD5[" + strCalcFileMD5 + "] zstd?[" + zB + ']', null);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public e65.q fa(String str, String str2, r5 r5Var) {
        if (str == null || str.length() == 0) {
            m2.e("MicroMsg.AppBrandLaunchDataPrefetchExportServiceImpl", "prefetchContactAndPkgDownloadInfo EMPTY USERNAME", null);
            return ma5.h.b(null);
        }
        ma5.g gVarI = ma5.h.a().i(new c(str)).i(new f(r5Var, str2, str));
        kotlin.jvm.internal.o.f(gVarI, "$logic(...)");
        return gVarI;
    }

    public void ga(String str, o0.a aVar) {
        if (!(str == null || str.length() == 0)) {
            k1.f71462a.a(b0.c(str), w0.WX_OPEN_SDK_PRE_FETCH, new g(aVar, str));
        } else if (aVar != null) {
        }
    }
}
