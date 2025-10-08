package pn3;

import bv4.n0;
import com.tencent.mm.autogen.events.ScanTranslationEvent;
import com.tencent.mm.autogen.mmdata.rpt.OCRTranslateReportStruct;
import com.tencent.mm.plugin.scanner.model.j0;
import com.tencent.mm.plugin.scanner.p0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import dl.bt;
import go3.j2;
import go3.k2;
import java.util.HashMap;
import rg0.j1;

/* loaded from: classes11.dex */
public class x implements j2 {

    /* renamed from: a */
    public final /* synthetic */ String f329087a;

    /* renamed from: b */
    public final /* synthetic */ OCRTranslateReportStruct f329088b;

    /* renamed from: c */
    public final /* synthetic */ long f329089c;

    /* renamed from: d */
    public final /* synthetic */ ScanTranslationEvent f329090d;

    /* renamed from: e */
    public final /* synthetic */ String f329091e;

    /* renamed from: f */
    public final /* synthetic */ HashMap f329092f;

    /* renamed from: g */
    public final /* synthetic */ HashMap f329093g;

    public x(y yVar, String str, OCRTranslateReportStruct oCRTranslateReportStruct, long j16, ScanTranslationEvent scanTranslationEvent, String str2, HashMap map, HashMap map2) {
        this.f329087a = str;
        this.f329088b = oCRTranslateReportStruct;
        this.f329089c = j16;
        this.f329090d = scanTranslationEvent;
        this.f329091e = str2;
        this.f329092f = map;
        this.f329093g = map2;
    }

    @Override // go3.j2
    public void a(String str, k2 k2Var) {
        if (x8.K0(str) || !str.equals(this.f329087a)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j16 = this.f329089c;
        long j17 = jCurrentTimeMillis - j16;
        OCRTranslateReportStruct oCRTranslateReportStruct = this.f329088b;
        oCRTranslateReportStruct.f56829g = j17;
        m2.j("ScanTranslationListener", "upload img cost %d", Long.valueOf(j17));
        oCRTranslateReportStruct.f56835m = oCRTranslateReportStruct.b("FileID", k2Var.f254930b, true);
        oCRTranslateReportStruct.f56836n = oCRTranslateReportStruct.b("AesKey", k2Var.f254931c, true);
        int i16 = k2Var.f254929a;
        HashMap map = this.f329093g;
        HashMap map2 = this.f329092f;
        ScanTranslationEvent scanTranslationEvent = this.f329090d;
        if (i16 != 0) {
            oCRTranslateReportStruct.f56828f = 3L;
            oCRTranslateReportStruct.f56831i = System.currentTimeMillis() - j16;
            oCRTranslateReportStruct.k();
            map2.remove(Integer.valueOf(scanTranslationEvent.f52084g.f212439b));
            bt btVar = scanTranslationEvent.f52084g;
            map.remove(Integer.valueOf(btVar.f212439b));
            m2.j("ScanTranslationListener", "translationReports size %d, translationUpload size %d, errCode: %s", Integer.valueOf(map2.size()), Integer.valueOf(map.size()), Integer.valueOf(k2Var.f254929a));
            ((p0) n0.c(p0.class)).Ma(btVar.f212439b);
            return;
        }
        if (!x8.N0(k2Var.f254930b, k2Var.f254931c)) {
            m2.j("ScanTranslationListener", "upload img success, fileId %s", k2Var.f254930b);
            bt btVar2 = scanTranslationEvent.f52084g;
            j1.d().g(new j0(btVar2.f212438a, btVar2.f212439b, (int) w6.l(this.f329091e), k2Var.f254930b, k2Var.f254931c, 1, 2));
            return;
        }
        oCRTranslateReportStruct.f56828f = 3L;
        oCRTranslateReportStruct.f56831i = System.currentTimeMillis() - j16;
        oCRTranslateReportStruct.k();
        map2.remove(Integer.valueOf(scanTranslationEvent.f52084g.f212439b));
        bt btVar3 = scanTranslationEvent.f52084g;
        map.remove(Integer.valueOf(btVar3.f212439b));
        m2.j("ScanTranslationListener", "translationReports size %d, translationUpload size %d", Integer.valueOf(map2.size()), Integer.valueOf(map.size()));
        ((p0) n0.c(p0.class)).Ma(btVar3.f212439b);
    }
}
