package com.tencent.mm.plugin.appbrand.appstorage;

import com.tencent.mm.autogen.mmdata.rpt.WeAppFileSystemTempFileLastOccupationStatStruct;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/appstorage/i0;", "Lcom/tencent/mm/ipcinvoker/i;", "Lcom/tencent/mm/plugin/appbrand/appstorage/AppBrandStorageQuotaManager$CleanupTempFilesOnExitParams;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes8.dex */
final class i0 implements com.tencent.mm.ipcinvoker.i<AppBrandStorageQuotaManager$CleanupTempFilesOnExitParams, IPCVoid> {
    public static final WeAppFileSystemTempFileLastOccupationStatStruct a(i0 i0Var, AppBrandStorageQuotaManager$CleanupTempFilesOnExitParams appBrandStorageQuotaManager$CleanupTempFilesOnExitParams) {
        i0Var.getClass();
        WeAppFileSystemTempFileLastOccupationStatStruct weAppFileSystemTempFileLastOccupationStatStruct = new WeAppFileSystemTempFileLastOccupationStatStruct();
        weAppFileSystemTempFileLastOccupationStatStruct.f59356j = 1L;
        weAppFileSystemTempFileLastOccupationStatStruct.f59350d = weAppFileSystemTempFileLastOccupationStatStruct.b("AppId", appBrandStorageQuotaManager$CleanupTempFilesOnExitParams.f71714d, true);
        weAppFileSystemTempFileLastOccupationStatStruct.f59351e = appBrandStorageQuotaManager$CleanupTempFilesOnExitParams.f71720m;
        int i16 = appBrandStorageQuotaManager$CleanupTempFilesOnExitParams.f71721n;
        weAppFileSystemTempFileLastOccupationStatStruct.f59352f = i16 != 1 ? i16 != 2 ? i16 != 3 ? null : fl.f.demo : fl.f.debug : fl.f.release;
        weAppFileSystemTempFileLastOccupationStatStruct.f59353g = appBrandStorageQuotaManager$CleanupTempFilesOnExitParams.f71722o;
        return weAppFileSystemTempFileLastOccupationStatStruct;
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        AppBrandStorageQuotaManager$CleanupTempFilesOnExitParams appBrandStorageQuotaManager$CleanupTempFilesOnExitParams = (AppBrandStorageQuotaManager$CleanupTempFilesOnExitParams) obj;
        if (appBrandStorageQuotaManager$CleanupTempFilesOnExitParams != null) {
            ((rd5.t0) rd5.t0.f344539d).q(new h0(appBrandStorageQuotaManager$CleanupTempFilesOnExitParams, this, appBrandStorageQuotaManager$CleanupTempFilesOnExitParams), "AppBrandStorageQuotaManager");
        }
    }
}
