package pn3;

import bv4.n0;
import com.tencent.mm.autogen.events.CancelScanTranslationEvent;
import com.tencent.mm.autogen.mmdata.rpt.OCRTranslateReportStruct;
import com.tencent.mm.plugin.scanner.model.u2;
import com.tencent.mm.plugin.scanner.p0;
import com.tencent.mm.sdk.event.IEvent;
import dl.s1;
import go3.m2;
import java.util.HashMap;

/* loaded from: classes4.dex */
public class a extends com.tencent.mm.sdk.event.n {
    public a() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        String str;
        CancelScanTranslationEvent cancelScanTranslationEvent = (CancelScanTranslationEvent) iEvent;
        HashMap map = ((p0) n0.c(p0.class)).f149804o;
        HashMap map2 = ((p0) n0.c(p0.class)).f149805p;
        HashMap map3 = ((p0) n0.c(p0.class)).f149806q;
        u2 u2Var = (u2) map.get(Integer.valueOf(cancelScanTranslationEvent.f51374g.f214040b));
        if (u2Var != null && (str = u2Var.f149717f) != null && !str.isEmpty()) {
            m2 m2Var = m2.f254946a;
            ((wv.l) ((xv.z) n0.c(xv.z.class))).ma(str);
        }
        s1 s1Var = cancelScanTranslationEvent.f51374g;
        if (s1Var.f214039a != 1 || !map.containsKey(Integer.valueOf(s1Var.f214040b))) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("CancelTranslationListener", "cancel translate sessionId %d", Integer.valueOf(s1Var.f214040b));
        map.remove(Integer.valueOf(s1Var.f214040b));
        if (!map2.containsKey(Integer.valueOf(s1Var.f214040b)) || !map3.containsKey(Integer.valueOf(s1Var.f214040b))) {
            return true;
        }
        ((OCRTranslateReportStruct) map2.get(Integer.valueOf(s1Var.f214040b))).f56828f = 2L;
        ((OCRTranslateReportStruct) map2.get(Integer.valueOf(s1Var.f214040b))).f56831i = System.currentTimeMillis() - ((Long) map3.get(Integer.valueOf(s1Var.f214040b))).longValue();
        ((OCRTranslateReportStruct) map2.get(Integer.valueOf(s1Var.f214040b))).k();
        map2.remove(Integer.valueOf(s1Var.f214040b));
        map3.remove(Integer.valueOf(s1Var.f214040b));
        com.tencent.mm.sdk.platformtools.m2.j("CancelTranslationListener", "translationReports size %d, translationUpload size %d", Integer.valueOf(map2.size()), Integer.valueOf(map3.size()));
        return true;
    }
}
