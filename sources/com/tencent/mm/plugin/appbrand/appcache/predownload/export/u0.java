package com.tencent.mm.plugin.appbrand.appcache.predownload.export;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;
import com.tencent.mm.plugin.appbrand.appcache.n8;
import com.tencent.mm.plugin.appbrand.appcache.w8;
import com.tencent.mm.plugin.appbrand.appcache.z9;
import com.tencent.mm.plugin.appbrand.service.i5;
import com.tencent.mm.sdk.platformtools.k1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00040\u0004H\n\u00a2\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Lcom/tencent/mm/ipcinvoker/type/IPCBoolean;", "kotlin.jvm.PlatformType", "it", "Lcom/tencent/mm/plugin/appbrand/appcache/predownload/export/WxaPkgStorageExportServiceIPC$PkgParams;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
final class u0<InputType, ResultType> implements com.tencent.mm.ipcinvoker.k0 {
    static {
        new u0();
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        String string;
        WxaPkgStorageExportServiceIPC$PkgParams wxaPkgStorageExportServiceIPC$PkgParams = (WxaPkgStorageExportServiceIPC$PkgParams) obj;
        String str = wxaPkgStorageExportServiceIPC$PkgParams.f71373d;
        bv4.m mVarC = bv4.n0.c(i5.class);
        kotlin.jvm.internal.o.e(mVarC, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.appcache.predownload.export.WxaPkgStorageExportServiceImpl");
        String str2 = wxaPkgStorageExportServiceIPC$PkgParams.f71376g;
        boolean zS = false;
        if (w6.k(str2)) {
            if (!(str == null || str.length() == 0)) {
                if (x8.K0(null)) {
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(str);
                    sb6.append(x8.K0(null) ? "" : "$null");
                    string = sb6.toString();
                } else {
                    string = null;
                }
                int i16 = wxaPkgStorageExportServiceIPC$PkgParams.f71375f;
                String strF = n8.f(string, i16);
                if (k1.a(str2, strF, false)) {
                    try {
                        kotlin.jvm.internal.o.d(strF);
                        String strD = WxaPkgWrappingInfo.d(new r6(z7.a(strF)));
                        w8 w8Var = new w8();
                        w8Var.field_appId = str;
                        w8Var.field_version = i16;
                        w8Var.field_debugType = 0;
                        w8Var.field_pkgPath = strF;
                        w8Var.field_versionMd5 = strD;
                        w8Var.field_NewMd5 = strD;
                        ((h9) bv4.n0.c(h9.class)).getClass();
                        h9.Ra();
                        z9 z9VarGa = h9.ga();
                        if (z9VarGa != null) {
                            zS = z9VarGa.s(w8Var);
                        } else {
                            m2.e("MicroMsg.WxaPkgStorageExportServiceImpl", "insertPkg failed: appId:" + str + ", version:" + i16 + ", filePath:" + str2 + ", storage is null", null);
                        }
                    } catch (IOException e16) {
                        m2.e("MicroMsg.WxaPkgStorageExportServiceImpl", "insertPkg(appId:" + str + ", version:" + i16 + ", filePath:" + str2 + "), get exception:" + e16, null);
                    }
                } else {
                    m2.e("MicroMsg.WxaPkgStorageExportServiceImpl", "copy pkg failed: appId[%s] version[%d] from %s to %s", str, Integer.valueOf(i16), str2, strF);
                }
            }
        }
        return new IPCBoolean(zS);
    }
}
