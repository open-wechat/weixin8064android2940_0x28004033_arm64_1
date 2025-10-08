package com.tencent.mm.plugin.appbrand.appstorage;

import com.tencent.mm.autogen.mmdata.rpt.WeAppFileSystemTempFileLastOccupationStatStruct;
import com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig;
import com.tencent.mm.vfs.t6;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public abstract class r0 {

    /* renamed from: a */
    public static final q0 f71906a = new q0(null);

    /* renamed from: b */
    public static final long f71907b = TimeUnit.DAYS.toMillis(1);

    /* renamed from: c */
    public static final t6 f71908c = m0.f71863a;

    public static final void a() {
        q0 q0Var = f71906a;
        long j16 = AppBrandGlobalSystemConfig.b().f72783g * 1048576;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandTempFileCleaner", "checkTotalTempFileLimitSync limit:" + j16, null);
        if (j16 <= 0) {
            return;
        }
        WeAppFileSystemTempFileLastOccupationStatStruct weAppFileSystemTempFileLastOccupationStatStruct = new WeAppFileSystemTempFileLastOccupationStatStruct();
        q0Var.b(j16, weAppFileSystemTempFileLastOccupationStatStruct);
        if (weAppFileSystemTempFileLastOccupationStatStruct.f59359m > 0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(com.tencent.mm.plugin.appbrand.jsapi.nfc.j.CTRL_INDEX, 248);
        }
    }
}
