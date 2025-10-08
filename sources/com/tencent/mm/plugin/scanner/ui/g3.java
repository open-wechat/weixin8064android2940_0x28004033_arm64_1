package com.tencent.mm.plugin.scanner.ui;

import com.tencent.mm.autogen.mmdata.rpt.OCRTranslateReportStruct;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;

/* loaded from: classes11.dex */
public final class g3 implements go3.j2 {

    /* renamed from: a */
    public final /* synthetic */ ScanTranslationResultUI f150214a;

    /* renamed from: b */
    public final /* synthetic */ String f150215b;

    public g3(ScanTranslationResultUI scanTranslationResultUI, String str) {
        this.f150214a = scanTranslationResultUI;
        this.f150215b = str;
    }

    @Override // go3.j2
    public void a(String str, go3.k2 result) {
        kotlin.jvm.internal.o.g(result, "result");
        if (x8.K0(str)) {
            return;
        }
        ScanTranslationResultUI scanTranslationResultUI = this.f150214a;
        if (kotlin.jvm.internal.o.b(str, scanTranslationResultUI.f150041v)) {
            long jCurrentTimeMillis = (int) (System.currentTimeMillis() - scanTranslationResultUI.E[1]);
            OCRTranslateReportStruct oCRTranslateReportStruct = scanTranslationResultUI.D;
            oCRTranslateReportStruct.f56829g = jCurrentTimeMillis;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationResultUI", "scanTranslate upload img cost %d, errCode: %d", Long.valueOf(oCRTranslateReportStruct.f56829g), Integer.valueOf(result.f254929a));
            oCRTranslateReportStruct.f56835m = oCRTranslateReportStruct.b("FileID", result.f254930b, true);
            oCRTranslateReportStruct.f56836n = oCRTranslateReportStruct.b("AesKey", result.f254931c, true);
            int i16 = result.f254929a;
            String str2 = this.f150215b;
            if (i16 == -21009 || i16 == -21000) {
                com.tencent.mm.sdk.platformtools.x3.h(new d3(scanTranslationResultUI));
                oCRTranslateReportStruct.f56828f = 3L;
            } else if (i16 != 0) {
                com.tencent.mm.sdk.platformtools.x3.h(new f3(scanTranslationResultUI));
                oCRTranslateReportStruct.f56828f = 3L;
            } else if (x8.N0(result.f254930b, result.f254931c)) {
                com.tencent.mm.sdk.platformtools.x3.h(new b3(scanTranslationResultUI));
                oCRTranslateReportStruct.f56828f = 3L;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationResultUI", "fileId %s", result.f254930b);
                rg0.j1.d().g(new com.tencent.mm.plugin.scanner.model.j0(scanTranslationResultUI.f150044y, (int) w6.l(str2), result.f254930b, result.f254931c, 1, 2));
            }
            if (scanTranslationResultUI.f150045z != 1 || scanTranslationResultUI.C == 0) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("delete tmp path %s", str2, null);
            w6.h(str2);
        }
    }
}
