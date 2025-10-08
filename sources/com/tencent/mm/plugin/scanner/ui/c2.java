package com.tencent.mm.plugin.scanner.ui;

import com.tencent.mm.autogen.mmdata.rpt.OCRTranslateReportStruct;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;

/* loaded from: classes11.dex */
public class c2 implements go3.j2 {

    /* renamed from: a */
    public final /* synthetic */ String f150186a;

    /* renamed from: b */
    public final /* synthetic */ ScanTranslationCaptureUI f150187b;

    public c2(ScanTranslationCaptureUI scanTranslationCaptureUI, String str) {
        this.f150187b = scanTranslationCaptureUI;
        this.f150186a = str;
    }

    @Override // go3.j2
    public void a(String str, go3.k2 k2Var) {
        if (x8.K0(str)) {
            return;
        }
        ScanTranslationCaptureUI scanTranslationCaptureUI = this.f150187b;
        if (str.equals(scanTranslationCaptureUI.f150022z)) {
            long jCurrentTimeMillis = (int) (System.currentTimeMillis() - scanTranslationCaptureUI.Q[1]);
            OCRTranslateReportStruct oCRTranslateReportStruct = scanTranslationCaptureUI.P;
            oCRTranslateReportStruct.f56829g = jCurrentTimeMillis;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationCaptureUI", "upload img cost %d", Long.valueOf(oCRTranslateReportStruct.f56829g));
            oCRTranslateReportStruct.f56835m = oCRTranslateReportStruct.b("FileID", k2Var.f254930b, true);
            oCRTranslateReportStruct.f56836n = oCRTranslateReportStruct.b("AesKey", k2Var.f254931c, true);
            int i16 = k2Var.f254929a;
            String str2 = this.f150186a;
            if (i16 == -21009 || i16 == -21000) {
                com.tencent.mm.sdk.platformtools.x3.h(new z1(this));
                oCRTranslateReportStruct.f56828f = 3L;
            } else if (i16 != 0) {
                com.tencent.mm.sdk.platformtools.x3.h(new b2(this));
                oCRTranslateReportStruct.f56828f = 3L;
            } else if (x8.N0(k2Var.f254930b, k2Var.f254931c)) {
                com.tencent.mm.sdk.platformtools.x3.h(new x1(this));
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationCaptureUI", "fileId %s", k2Var.f254930b);
                rg0.j1.d().g(new com.tencent.mm.plugin.scanner.model.j0(scanTranslationCaptureUI.H, (int) w6.l(str2), k2Var.f254930b, k2Var.f254931c, 1, 2));
            }
            if (scanTranslationCaptureUI.I != 1 || scanTranslationCaptureUI.N == 0) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("delete tmp path %s", str2, null);
            w6.h(str2);
        }
    }
}
