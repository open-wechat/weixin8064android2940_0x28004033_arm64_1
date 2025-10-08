package com.tencent.mm.plugin.appbrand.jsapi.file;

import com.tencent.mm.autogen.mmdata.rpt.WeAppFileSystemTempFileSingleAllocStatStruct;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySessionRuntime;

/* loaded from: classes8.dex */
public abstract class e {
    public static final WeAppFileSystemTempFileSingleAllocStatStruct a(QualitySessionRuntime qualitySessionRuntime) {
        WeAppFileSystemTempFileSingleAllocStatStruct weAppFileSystemTempFileSingleAllocStatStruct = new WeAppFileSystemTempFileSingleAllocStatStruct();
        weAppFileSystemTempFileSingleAllocStatStruct.f59362d = weAppFileSystemTempFileSingleAllocStatStruct.b("AppId", qualitySessionRuntime.f83043e, true);
        weAppFileSystemTempFileSingleAllocStatStruct.f59363e = qualitySessionRuntime.f83047i;
        int i16 = qualitySessionRuntime.f83044f;
        weAppFileSystemTempFileSingleAllocStatStruct.f59364f = i16 != 1 ? i16 != 2 ? i16 != 3 ? null : fl.g.demo : fl.g.debug : fl.g.release;
        weAppFileSystemTempFileSingleAllocStatStruct.f59365g = qualitySessionRuntime.f83045g;
        return weAppFileSystemTempFileSingleAllocStatStruct;
    }
}
