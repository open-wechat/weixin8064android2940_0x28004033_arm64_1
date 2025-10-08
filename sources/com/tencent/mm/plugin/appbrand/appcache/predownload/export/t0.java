package com.tencent.mm.plugin.appbrand.appcache.predownload.export;

import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionInfo;
import com.tencent.mm.plugin.appbrand.service.i5;
import h21.b5;
import h21.k2;
import h21.q3;
import h21.s3;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00040\u0004H\n\u00a2\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Lcom/tencent/mm/ipcinvoker/type/IPCInteger;", "kotlin.jvm.PlatformType", "data", "Lcom/tencent/mm/plugin/appbrand/appcache/predownload/export/WxaPkgStorageExportServiceIPC$PkgParams;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
final class t0<InputType, ResultType> implements com.tencent.mm.ipcinvoker.k0 {
    static {
        new t0();
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        b5 b5VarV1;
        WxaAttributes$WxaVersionInfo wxaAttributes$WxaVersionInfoF0;
        q11.i iVarX0;
        String str = ((WxaPkgStorageExportServiceIPC$PkgParams) obj).f71373d;
        bv4.m mVarC = bv4.n0.c(i5.class);
        kotlin.jvm.internal.o.e(mVarC, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.appcache.predownload.export.WxaPkgStorageExportServiceImpl");
        boolean z16 = true;
        int i16 = 0;
        if (!(str == null || str.length() == 0)) {
            ((h9) bv4.n0.c(h9.class)).getClass();
            h9.Ra();
            String strE = q3.e(str);
            if (strE == null || strE.length() == 0) {
                strE = (String) k2.f258233d.get(str);
            }
            if (strE != null && strE.length() != 0) {
                z16 = false;
            }
            int i17 = (z16 || (iVarX0 = ((q11.j) h9.Ma(q11.j.class)).x0(strE)) == null) ? 0 : iVarX0.field_appVersion;
            if (i17 >= 0) {
                i16 = i17;
            } else {
                s3 s3VarPa = h9.Pa();
                if (s3VarPa != null && (b5VarV1 = s3VarPa.v1(str, "versionInfo")) != null && (wxaAttributes$WxaVersionInfoF0 = b5VarV1.F0()) != null) {
                    i16 = wxaAttributes$WxaVersionInfoF0.f73023d;
                }
            }
        }
        return new IPCInteger(i16);
    }
}
