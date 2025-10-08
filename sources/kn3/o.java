package kn3;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.OCRTranslateReportStruct;
import com.tencent.mm.modelbase.j1;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.scanner.model.j0;
import com.tencent.mm.plugin.scanner.model.u2;
import com.tencent.mm.plugin.scanner.p0;
import com.tencent.mm.plugin.scanner.q0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import go3.n2;
import go3.o2;
import go3.p2;
import java.util.LinkedList;
import java.util.List;
import wq4.kk4;

/* loaded from: classes11.dex */
public class o implements j1 {
    @Override // com.tencent.mm.modelbase.j1
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws Throwable {
        p0 p0Var = (p0) n0.c(p0.class);
        p0Var.getClass();
        m2.j("MicroMsg.PluginScanTranslation", "onSceneEnd errType %d, errCode %d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (n1Var.getType() == 294) {
            j0 j0Var = (j0) n1Var;
            int i18 = j0Var.f149612h;
            if (i16 != 0 || i17 != 0) {
                if (p0Var.f149805p.containsKey(Integer.valueOf(i18)) && p0Var.f149806q.containsKey(Integer.valueOf(i18))) {
                    ((OCRTranslateReportStruct) p0Var.f149805p.get(Integer.valueOf(i18))).f56831i = System.currentTimeMillis() - ((Long) p0Var.f149806q.get(Integer.valueOf(i18))).longValue();
                    ((OCRTranslateReportStruct) p0Var.f149805p.get(Integer.valueOf(i18))).f56828f = 5L;
                    ((OCRTranslateReportStruct) p0Var.f149805p.get(Integer.valueOf(i18))).k();
                    p0Var.f149805p.remove(Integer.valueOf(i18));
                    p0Var.f149806q.remove(Integer.valueOf(i18));
                    m2.j("MicroMsg.PluginScanTranslation", "translationReports size %d, translationUpload size %d", Integer.valueOf(p0Var.f149805p.size()), Integer.valueOf(p0Var.f149806q.size()));
                }
                p0Var.Ma(i18);
                return;
            }
            m2.j("MicroMsg.PluginScanTranslation", "TranslationSpr useNewCgi: %d newOcrmt: %s", 1, String.valueOf(j0Var.f149617p));
            if (j0Var.f149617p) {
                p0Var.Na(i18, j0Var, p0Var.f149807r);
                return;
            }
            List list = j0Var.f149611g;
            if (list == null) {
                m2.s("MicroMsg.PluginScanTranslation", "startTranslation, translationInfos is null, sessionId: " + i18, null);
                return;
            }
            LinkedList linkedList = (LinkedList) list;
            m2.j("MicroMsg.PluginScanTranslation", "session %d, angle %f, translationInfos length %d", Integer.valueOf(i18), Float.valueOf(j0Var.K()), Integer.valueOf(linkedList.size()));
            if (p0Var.f149805p.containsKey(Integer.valueOf(i18))) {
                ((OCRTranslateReportStruct) p0Var.f149805p.get(Integer.valueOf(i18))).f56830h = System.currentTimeMillis() - j0Var.f149613i;
            }
            if (linkedList.size() <= 0 || !p0Var.f149804o.containsKey(Integer.valueOf(i18))) {
                if (p0Var.f149805p.containsKey(Integer.valueOf(i18)) && p0Var.f149806q.containsKey(Integer.valueOf(i18))) {
                    ((OCRTranslateReportStruct) p0Var.f149805p.get(Integer.valueOf(i18))).f56831i = System.currentTimeMillis() - ((Long) p0Var.f149806q.get(Integer.valueOf(i18))).longValue();
                }
                p0Var.Ma(i18);
                return;
            }
            u2 u2Var = (u2) p0Var.f149804o.get(Integer.valueOf(i18));
            if (u2Var == null) {
                m2.e("MicroMsg.PluginScanTranslation", "startTranslation, record is null, sessionId: " + i18, null);
            } else {
                u2Var.f149714c = j0Var.f149617p ? j0Var.f149622u : ((kk4) j0Var.f149609e.f66621b.f66604a).f403203h;
                u2Var.f149715d = j0Var.L();
                boolean z16 = j0Var.f149617p;
                u2Var.f149716e = z16 ? j0Var.f149624w : ((kk4) j0Var.f149609e.f66621b.f66604a).f403205m;
                u2Var.f149718g = j0Var.f149615n;
                u2Var.f149719h = j0Var.f149616o;
                u2Var.f149720i = z16 ? j0Var.f149618q : "";
                u2Var.f149721j = z16 ? j0Var.f149619r : "";
                p2 p2VarFa = p0Var.Fa();
                float fK = j0Var.K();
                String str2 = u2Var.f149713b;
                o2 o2Var = p0Var.f149807r;
                p2VarFa.getClass();
                if (i18 != 0 && linkedList.size() > 0 && o2Var != null) {
                    Bitmap bitmapF = x.F(str2, new BitmapFactory.Options());
                    if (bitmapF == null) {
                        ((q0) o2Var).q5(i18, null);
                    } else {
                        if (p2VarFa.f255019a != 0 && i18 != p2VarFa.f255019a) {
                            m2.j("MicroMsg.ScanTranslationRender", "stop current session %d, start new session %d", Integer.valueOf(p2VarFa.f255019a), Integer.valueOf(i18));
                            p2VarFa.f255019a = 0;
                            p2VarFa.f255020b = null;
                        }
                        p2VarFa.f255019a = i18;
                        p2VarFa.f255020b = o2Var;
                        new n2(p2VarFa, i18, list, fK, bitmapF).f(new Void[0]);
                    }
                }
            }
            OCRTranslateReportStruct oCRTranslateReportStruct = (OCRTranslateReportStruct) p0Var.f149805p.get(Integer.valueOf(i18));
            if (oCRTranslateReportStruct != null) {
                oCRTranslateReportStruct.f56828f = 1L;
                return;
            }
            m2.e("MicroMsg.PluginScanTranslation", "startTranslation, report is null, sessionId: " + i18, null);
        }
    }
}
