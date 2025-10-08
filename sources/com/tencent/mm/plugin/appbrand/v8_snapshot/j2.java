package com.tencent.mm.plugin.appbrand.v8_snapshot;

import com.tencent.mm.plugin.appbrand.appcache.AssetReader;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;

/* loaded from: classes8.dex */
public abstract class j2 {
    public static final String a(ICommLibReader iCommLibReader) {
        kotlin.jvm.internal.o.g(iCommLibReader, "<this>");
        String strChecksumMd5 = iCommLibReader.getF85410d().checksumMd5();
        return strChecksumMd5 == null ? "" : strChecksumMd5;
    }

    public static final String b(ICommLibReader iCommLibReader) {
        kotlin.jvm.internal.o.g(iCommLibReader, "<this>");
        String strPkgPath = iCommLibReader.getF85410d().pkgPath();
        return ((strPkgPath == null || strPkgPath.length() == 0) && (iCommLibReader instanceof AssetReader)) ? "/assets/wxa_library" : strPkgPath;
    }
}
