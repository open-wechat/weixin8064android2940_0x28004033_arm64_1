package bb4;

import androidx.exifinterface.media.ExifInterface;
import aw0.v1;
import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.VideoCompositionPerformanceStruct;
import com.tencent.mm.plugin.sight.base.AdaptiveAdjustBitrate;
import ei3.n;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import kotlin.jvm.internal.o;
import l65.j;
import l65.r;
import l65.w;
import mb4.g;
import mb4.h;
import mu0.m;
import org.json.JSONException;
import org.json.JSONObject;
import wk5.i0;

/* loaded from: classes13.dex */
public final class f {

    /* renamed from: a */
    public final String f14093a = "MicroMsg.CompositionVideoTranscoderImpl@" + hashCode();

    /* renamed from: b */
    public m f14094b;

    /* renamed from: c */
    public boolean f14095c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v18, types: [mb4.e, mb4.f] */
    public static final void a(f fVar, int i16, float f16, w wVar, aw0.c cVar, r rVar, long j16, String str, int i17) throws JSONException {
        g gVar;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i18 = i16;
        fVar.getClass();
        if (i18 < 0) {
            i18 = -i18;
        }
        String string = UUID.randomUUID().toString();
        o.f(string, "toString(...)");
        VideoCompositionPerformanceStruct videoCompositionPerformanceStructC = pb4.c.f326501a.c(string);
        videoCompositionPerformanceStructC.f58645g = rVar.f296225c;
        videoCompositionPerformanceStructC.f58650l = i18;
        videoCompositionPerformanceStructC.f58653o = j16;
        videoCompositionPerformanceStructC.f58651m = 1L;
        videoCompositionPerformanceStructC.A = 0L;
        videoCompositionPerformanceStructC.B = 5L;
        h hVar = new h();
        hVar.f303794d = false;
        Iterator it = wVar.f296265l.iterator();
        while (it.hasNext()) {
            j it5 = (j) it.next();
            pb4.c cVar2 = pb4.c.f326501a;
            o.g(it5, "it");
            int i19 = it5.f296187b;
            if (i19 == 2) {
                g gVar2 = new g();
                gVar2.f303775f = it5.f296193h;
                cVar2.e(gVar2, it5.f296186a);
                gVar = gVar2;
            } else if (i19 == 1) {
                ?? eVar = new mb4.e();
                ArrayList arrayList3 = eVar.f303771b;
                arrayList3.add(Integer.valueOf(it5.f296196k));
                arrayList3.add(Integer.valueOf(it5.f296197l));
                gVar = eVar;
            } else {
                gVar = null;
            }
            if (gVar != null) {
                gVar.f303770a = i19;
            }
            if (gVar != null && (arrayList2 = gVar.f303772c) != null) {
                arrayList2.add(Long.valueOf(it5.f296189d));
            }
            if (gVar != null && (arrayList = gVar.f303772c) != null) {
                arrayList.add(Long.valueOf(it5.f296190e));
            }
            g gVar3 = gVar instanceof g ? gVar : null;
            if (gVar3 != null) {
                gVar3.f303787r = wVar.f296267n != null;
                String strD = com.tencent.mm.plugin.vlog.model.f.f165518a.d(gVar.f303778i);
                o.g(strD, "<set-?>");
                gVar3.f303788s = strD;
            }
            if (gVar != null) {
                hVar.f303791a.add(gVar);
            }
        }
        String string2 = hVar.b().toString();
        o.f(string2, "toString(...)");
        videoCompositionPerformanceStructC.C = videoCompositionPerformanceStructC.b("OriginMediaInfo", i0.r(string2, ",", ";", false), true);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("colorRange", rVar.f296236n);
        jSONObject.put("colorStandard", rVar.f296237o);
        jSONObject.put("colorTransfer", rVar.f296238p);
        String string3 = jSONObject.toString();
        o.f(string3, "toString(...)");
        videoCompositionPerformanceStructC.D = videoCompositionPerformanceStructC.b(ExifInterface.TAG_COLOR_SPACE, i0.r(string3, ",", ";", false), true);
        v1 v1Var = cVar.f9700g;
        videoCompositionPerformanceStructC.G = v1Var.f10021a ? v1Var.f10022b : -1;
        videoCompositionPerformanceStructC.N = i17;
        pb4.c cVar3 = pb4.c.f326501a;
        cVar3.d(string, str);
        boolean z16 = cVar.f9698e;
        if (z16 && cVar.f9697d) {
            videoCompositionPerformanceStructC.f58660v = 1;
        } else if (cVar.f9697d) {
            videoCompositionPerformanceStructC.f58660v = 2;
        }
        videoCompositionPerformanceStructC.f58663y = z16 ? 1L : 0L;
        videoCompositionPerformanceStructC.E = videoCompositionPerformanceStructC.b("CpuName", i0.t(n.f221647b, ",", ";", false, 4, null), true);
        q65.h hVar2 = wVar.f296263j;
        q65.e eVar2 = hVar2 != null ? hVar2.f333523n : null;
        if (eVar2 != null) {
            videoCompositionPerformanceStructC.f58644f = ((Number) ((q65.d) eVar2.f333510d).invoke()).longValue();
            videoCompositionPerformanceStructC.f58658t = eVar2.f333509c;
            videoCompositionPerformanceStructC.f58659u = eVar2.f333508b;
        }
        float f17 = 100;
        videoCompositionPerformanceStructC.f58661w = (long) (AdaptiveAdjustBitrate.a(str, rVar.f296227e / 1000.0f, rVar.f296228f, rVar.f296229g, ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_audio_quality_analysis_switch, 0) == 1, wVar.f296266m) * f17);
        videoCompositionPerformanceStructC.f58662x = (long) (f16 * f17);
        cVar3.b(string);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x059e A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Type inference failed for: r3v24, types: [java.lang.Object, l65.j] */
    /* JADX WARN: Type inference failed for: r4v4, types: [long] */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r4v42, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r4v43, types: [int] */
    /* JADX WARN: Type inference failed for: r4v44 */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r4v48, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r4v49 */
    /* JADX WARN: Type inference failed for: r4v52, types: [long] */
    /* JADX WARN: Type inference failed for: r4v55 */
    /* JADX WARN: Type inference failed for: r4v56 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean b(java.lang.String r45, java.lang.String r46, aw0.c r47, di5.l r48) {
        /*
            Method dump skipped, instructions count: 1462
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bb4.f.b(java.lang.String, java.lang.String, aw0.c, di5.l):boolean");
    }
}
