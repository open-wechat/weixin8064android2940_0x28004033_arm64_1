package com.tencent.mm.plugin.scanner;

import android.graphics.Bitmap;
import com.tencent.mm.autogen.events.ScanTranslationResultEvent;
import com.tencent.mm.autogen.mmdata.rpt.OCRTranslateReportStruct;
import com.tencent.mm.plugin.scanner.model.s2;
import com.tencent.mm.plugin.scanner.model.u2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.w6;
import dl.ct;
import go3.o2;
import java.io.IOException;

/* loaded from: classes11.dex */
public class q0 implements o2 {

    /* renamed from: d */
    public final /* synthetic */ p0 f149815d;

    public q0(p0 p0Var) {
        this.f149815d = p0Var;
    }

    @Override // go3.o2
    public void q5(int i16, Bitmap bitmap) throws IOException {
        m2.j("MicroMsg.PluginScanTranslation", "drawTranslationResult() called with: sessionId = [" + i16 + "], newBitmap = [" + bitmap + "]", null);
        if (bitmap != null) {
            p0 p0Var = this.f149815d;
            if (p0Var.f149804o.containsKey(Integer.valueOf(i16))) {
                if (p0Var.f149805p.containsKey(Integer.valueOf(i16)) && p0Var.f149806q.containsKey(Integer.valueOf(i16))) {
                    ((OCRTranslateReportStruct) p0Var.f149805p.get(Integer.valueOf(i16))).f56831i = System.currentTimeMillis() - ((Long) p0Var.f149806q.get(Integer.valueOf(i16))).longValue();
                    ((OCRTranslateReportStruct) p0Var.f149805p.get(Integer.valueOf(i16))).k();
                    p0Var.f149805p.remove(Integer.valueOf(i16));
                    p0Var.f149806q.remove(Integer.valueOf(i16));
                    m2.j("MicroMsg.PluginScanTranslation", "translationReports size %d, translationUpload size %d", Integer.valueOf(p0Var.f149805p.size()), Integer.valueOf(p0Var.f149806q.size()));
                }
                if (rg0.j1.a()) {
                    String strCa = ((p0) bv4.n0.c(p0.class)).Ca("jpg");
                    try {
                        com.tencent.mm.sdk.platformtools.x.z0(bitmap, 80, Bitmap.CompressFormat.JPEG, strCa, false);
                        s2 s2Var = new s2();
                        u2 u2Var = (u2) p0Var.f149804o.get(Integer.valueOf(i16));
                        s2Var.field_originMD5 = z2.a(u2Var.f149712a + w6.m(u2Var.f149712a));
                        s2Var.field_resultFile = strCa;
                        s2Var.field_fromLang = u2Var.f149714c;
                        s2Var.field_toLang = u2Var.f149715d;
                        s2Var.field_brand = u2Var.f149716e;
                        s2Var.field_originalImageFileId = u2Var.f149718g;
                        s2Var.field_originalImageAesKey = u2Var.f149719h;
                        s2Var.field_resultImageFileId = u2Var.f149720i;
                        s2Var.field_resultImageAesKey = u2Var.f149721j;
                        m2.j("MicroMsg.PluginScanTranslation", "translate %d success, insert translate result %s", Integer.valueOf(i16), strCa);
                        ((p0) bv4.n0.c(p0.class)).Ka().G0(s2Var);
                        ScanTranslationResultEvent scanTranslationResultEvent = new ScanTranslationResultEvent();
                        ct ctVar = scanTranslationResultEvent.f52085g;
                        ctVar.f212513a = i16;
                        ctVar.f212515c = true;
                        ctVar.f212516d = strCa;
                        ctVar.getClass();
                        ctVar.getClass();
                        if (p0Var.f149805p.containsKey(Integer.valueOf(i16))) {
                            ctVar.f212514b = (int) ((OCRTranslateReportStruct) p0Var.f149805p.get(Integer.valueOf(i16))).f56826d;
                        }
                        scanTranslationResultEvent.e();
                        p0Var.f149804o.remove(Integer.valueOf(i16));
                    } catch (IOException e16) {
                        m2.n("MicroMsg.PluginScanTranslation", e16, "save translate result file error", new Object[0]);
                        p0Var.Ma(i16);
                    }
                }
            }
        }
    }
}
