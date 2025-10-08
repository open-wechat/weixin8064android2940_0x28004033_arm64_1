package com.tencent.mm.plugin.appbrand.jsapi.file;

import com.tencent.mm.autogen.mmdata.rpt.WeAppFileSystemTempFileLastOccupationStatStruct;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySessionRuntime;
import com.tencent.mm.vfs.r6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f76251d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f76252e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ QualitySessionRuntime f76253f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(List list, String str, QualitySessionRuntime qualitySessionRuntime) {
        super(0);
        this.f76251d = list;
        this.f76252e = str;
        this.f76253f = qualitySessionRuntime;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // di5.a
    public Object invoke() {
        List list = this.f76251d;
        String str = this.f76252e;
        QualitySessionRuntime qualitySessionRuntime = this.f76253f;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            fl.f fVar = null;
            if (!it.hasNext()) {
                break;
            }
            oh5.l lVar = (oh5.l) it.next();
            String str2 = (String) lVar.f319908e;
            if (str2 == null || wk5.n0.K(str2)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.AppBrandFileOccupationReporter", "reportOccupation: prefix = [%s] got a null path", lVar.f319907d);
            } else {
                WeAppFileSystemTempFileLastOccupationStatStruct weAppFileSystemTempFileLastOccupationStatStruct = new WeAppFileSystemTempFileLastOccupationStatStruct();
                weAppFileSystemTempFileLastOccupationStatStruct.f59356j = 0L;
                weAppFileSystemTempFileLastOccupationStatStruct.f59350d = weAppFileSystemTempFileLastOccupationStatStruct.b("AppId", str, true);
                if (com.tencent.mm.plugin.appbrand.l.e(str) != null) {
                    weAppFileSystemTempFileLastOccupationStatStruct.f59351e = r11.f258277r.pkgVersion;
                } else {
                    weAppFileSystemTempFileLastOccupationStatStruct.f59351e = qualitySessionRuntime.f83047i;
                }
                int i16 = qualitySessionRuntime.f83044f;
                if (i16 == 1) {
                    fVar = fl.f.release;
                } else if (i16 == 2) {
                    fVar = fl.f.debug;
                } else if (i16 == 3) {
                    fVar = fl.f.demo;
                }
                weAppFileSystemTempFileLastOccupationStatStruct.f59352f = fVar;
                weAppFileSystemTempFileLastOccupationStatStruct.f59353g = qualitySessionRuntime.f83045g;
                weAppFileSystemTempFileLastOccupationStatStruct.f59354h = fi5.d.c(com.tencent.mm.plugin.appbrand.appstorage.k1.c(new r6(str2)) / 1024.0d);
                weAppFileSystemTempFileLastOccupationStatStruct.f59355i = weAppFileSystemTempFileLastOccupationStatStruct.b("DirPrefix", (String) lVar.f319907d, true);
                fVar = weAppFileSystemTempFileLastOccupationStatStruct;
            }
            if (fVar != null) {
                arrayList.add(fVar);
            }
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            WeAppFileSystemTempFileLastOccupationStatStruct weAppFileSystemTempFileLastOccupationStatStruct2 = (WeAppFileSystemTempFileLastOccupationStatStruct) it5.next();
            if (ph5.v.f(new String[]{"tmp", "usr", "opendata", "ad"}).contains(weAppFileSystemTempFileLastOccupationStatStruct2.f59355i)) {
                if (kotlin.jvm.internal.o.b(weAppFileSystemTempFileLastOccupationStatStruct2.f59355i, "tmp")) {
                    try {
                        weAppFileSystemTempFileLastOccupationStatStruct2.f59357k = fi5.d.c(com.tencent.mm.plugin.appbrand.appstorage.k1.c(new r6(f2.e())) / 1024.0d);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppBrandFileOccupationReporter", "reportOccupation total temp folder size: " + weAppFileSystemTempFileLastOccupationStatStruct2.f59357k, null);
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.AppBrandFileOccupationReporter", "reportOccupation total temp folder get exception:" + e16, null);
                    }
                }
                weAppFileSystemTempFileLastOccupationStatStruct2.k();
            }
        }
        return oh5.f0.f319900a;
    }
}
