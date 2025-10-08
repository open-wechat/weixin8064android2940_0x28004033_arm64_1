package pn3;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.autogen.events.ScanTranslationEvent;
import com.tencent.mm.autogen.events.ScanTranslationResultEvent;
import com.tencent.mm.autogen.mmdata.rpt.OCRTranslateReportStruct;
import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.plugin.scanner.model.u2;
import com.tencent.mm.plugin.scanner.p0;
import com.tencent.mm.plugin.scanner.t0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.w6;
import dl.bt;
import dl.ct;
import gl.s9;
import java.util.HashMap;

/* loaded from: classes11.dex */
public class y extends com.tencent.mm.sdk.event.n {
    public y() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) throws Throwable {
        boolean z16;
        int i16;
        Bitmap bitmapF;
        ScanTranslationEvent scanTranslationEvent = (ScanTranslationEvent) iEvent;
        HashMap map = ((p0) n0.c(p0.class)).f149804o;
        HashMap map2 = ((p0) n0.c(p0.class)).f149805p;
        HashMap map3 = ((p0) n0.c(p0.class)).f149806q;
        bt btVar = scanTranslationEvent.f52084g;
        if (x8.K0(btVar.f212440c)) {
            z16 = false;
        } else {
            try {
                m2.j("ScanTranslationListener", "request to translate img %s, sessionId %d", btVar.f212440c, Integer.valueOf(btVar.f212439b));
                s9 s9VarX0 = ((p0) n0.c(p0.class)).Ka().x0(z2.a(btVar.f212440c + w6.m(btVar.f212440c)));
                String strC = k2.c(a3.f181960a);
                if (s9VarX0 != null && TextUtils.equals(s9VarX0.field_toLang, strC)) {
                    m2.j("ScanTranslationListener", "already has translation result, translateLanguageCode: " + strC, null);
                    String str = s9VarX0.field_resultFile;
                    if (w6.k(str)) {
                        ScanTranslationResultEvent scanTranslationResultEvent = new ScanTranslationResultEvent();
                        ct ctVar = scanTranslationResultEvent.f52085g;
                        ctVar.f212513a = btVar.f212439b;
                        ctVar.f212515c = true;
                        ctVar.f212516d = str;
                        scanTranslationResultEvent.e();
                        map.remove(Integer.valueOf(btVar.f212439b));
                        return true;
                    }
                    m2.s("ScanTranslationListener", "can not find old translation result!", null);
                }
                m2.j("ScanTranslationListener", "request translation, languageCode: " + strC, null);
                OCRTranslateReportStruct oCRTranslateReportStruct = new OCRTranslateReportStruct();
                switch (btVar.f212438a) {
                    case 1:
                        i16 = 4;
                        break;
                    case 2:
                        i16 = 5;
                        break;
                    case 3:
                        i16 = 6;
                        break;
                    case 4:
                        i16 = 7;
                        break;
                    case 5:
                        i16 = 8;
                        break;
                    case 6:
                        i16 = 9;
                        break;
                    case 7:
                        i16 = 10;
                        break;
                    default:
                        i16 = 0;
                        break;
                }
                oCRTranslateReportStruct.f56826d = i16;
                map2.put(Integer.valueOf(btVar.f212439b), oCRTranslateReportStruct);
                u2 u2Var = new u2();
                String str2 = btVar.f212440c;
                u2Var.f149712a = str2;
                u2Var.f149713b = str2;
                int orientationInDegree = Exif.fromFile(str2).getOrientationInDegree();
                m2.j("ScanTranslationListener", "original img degree %s", Integer.valueOf(orientationInDegree));
                String strDa = btVar.f212440c;
                String strC2 = go3.m2.c(strDa);
                u2Var.f149717f = strC2;
                if (orientationInDegree != 0 && (bitmapF = com.tencent.mm.sdk.platformtools.x.F(btVar.f212440c, new BitmapFactory.Options())) != null) {
                    Bitmap bitmapS0 = com.tencent.mm.sdk.platformtools.x.s0(bitmapF, orientationInDegree);
                    strDa = ((t0) ((com.tencent.mm.plugin.scanner.z) n0.c(com.tencent.mm.plugin.scanner.z.class))).da("jpg");
                    com.tencent.mm.sdk.platformtools.x.z0(bitmapS0, 80, Bitmap.CompressFormat.JPEG, strDa, false);
                    u2Var.f149713b = strDa;
                }
                String str3 = strDa;
                map.put(Integer.valueOf(btVar.f212439b), u2Var);
                long jCurrentTimeMillis = System.currentTimeMillis();
                map3.put(Integer.valueOf(btVar.f212439b), Long.valueOf(jCurrentTimeMillis));
                go3.m2.a(strC2, str3, 2, new x(this, strC2, oCRTranslateReportStruct, jCurrentTimeMillis, scanTranslationEvent, str3, map2, map3));
                return true;
            } catch (Exception e16) {
                z16 = false;
                m2.n("ScanTranslationListener", e16, "", new Object[0]);
                ((p0) n0.c(p0.class)).Ma(btVar.f212439b);
            }
        }
        return z16;
    }
}
