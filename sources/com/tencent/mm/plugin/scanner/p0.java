package com.tencent.mm.plugin.scanner;

import com.tencent.mm.autogen.events.ScanTranslationResultEvent;
import com.tencent.mm.autogen.mmdata.rpt.OCRTranslateReportStruct;
import com.tencent.mm.plugin.scanner.model.u2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.w6;
import dl.ct;
import gl.s9;
import go3.o2;
import go3.p2;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import wq4.kk4;

@cv4.b
/* loaded from: classes11.dex */
public class p0 extends ug0.o implements y {

    /* renamed from: m */
    public volatile p2 f149802m;

    /* renamed from: n */
    public co3.b f149803n;

    /* renamed from: o */
    public final HashMap f149804o = new HashMap();

    /* renamed from: p */
    public final HashMap f149805p = new HashMap();

    /* renamed from: q */
    public final HashMap f149806q = new HashMap();

    /* renamed from: r */
    public final o2 f149807r = new q0(this);

    /* renamed from: s */
    public boolean f149808s = false;

    static {
        new HashMap();
    }

    public String Ca(String str) throws IOException {
        StringBuilder sb6 = new StringBuilder();
        StringBuilder sb7 = new StringBuilder();
        ((t0) ((z) bv4.n0.c(z.class))).getClass();
        l1.da().sa();
        sb7.append(l1.da().aa());
        sb7.append("scan_result/");
        String string = sb7.toString();
        if (!this.f149808s) {
            w6.u(string);
            this.f149808s = true;
        }
        sb6.append(string);
        sb6.append(String.format("%s_%d.%s", "translation", Long.valueOf(System.currentTimeMillis()), str));
        return sb6.toString();
    }

    public p2 Fa() {
        if (this.f149802m == null) {
            synchronized (this) {
                if (this.f149802m == null) {
                    this.f149802m = new p2();
                }
            }
        }
        return this.f149802m;
    }

    public s9 Ia(String str) {
        String strA = z2.a(str + w6.m(str));
        m2.j("MicroMsg.PluginScanTranslation", "getTranslationResult %s, md5 %s", str, strA);
        return Ka().x0(strA);
    }

    public co3.b Ka() {
        rg0.j1.b().c();
        if (this.f149803n == null) {
            this.f149803n = new co3.b(rg0.j1.u().f345459f);
        }
        return this.f149803n;
    }

    public void Ma(int i16) {
        OCRTranslateReportStruct oCRTranslateReportStruct;
        ScanTranslationResultEvent scanTranslationResultEvent = new ScanTranslationResultEvent();
        ct ctVar = scanTranslationResultEvent.f52085g;
        ctVar.f212513a = i16;
        ctVar.f212515c = false;
        HashMap map = this.f149804o;
        if (map.containsKey(Integer.valueOf(i16)) && (oCRTranslateReportStruct = (OCRTranslateReportStruct) this.f149805p.get(Integer.valueOf(i16))) != null) {
            ctVar.f212514b = (int) oCRTranslateReportStruct.f56826d;
        }
        scanTranslationResultEvent.e();
        map.remove(Integer.valueOf(i16));
    }

    public hu0.m0 Na(final int i16, com.tencent.mm.plugin.scanner.model.j0 j0Var, final o2 o2Var) throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis() - j0Var.f149613i;
        HashMap map = this.f149805p;
        if (map.containsKey(Integer.valueOf(i16))) {
            ((OCRTranslateReportStruct) map.get(Integer.valueOf(i16))).f56830h = jCurrentTimeMillis;
        }
        m2.j("MicroMsg.PluginScanTranslation", "startTranslationSpr: sessionId:%s  scene cost:%s", Integer.valueOf(i16), String.valueOf(jCurrentTimeMillis));
        u2 u2Var = (u2) this.f149804o.get(Integer.valueOf(i16));
        if (u2Var == null) {
            m2.e("MicroMsg.PluginScanTranslation", "startTranslationSpr, record is null, sessionId: " + i16, null);
        } else {
            boolean z16 = j0Var.f149617p;
            com.tencent.mm.modelbase.o oVar = j0Var.f149609e;
            u2Var.f149714c = z16 ? j0Var.f149622u : ((kk4) oVar.f66621b.f66604a).f403203h;
            u2Var.f149715d = j0Var.L();
            boolean z17 = j0Var.f149617p;
            u2Var.f149716e = z17 ? j0Var.f149624w : ((kk4) oVar.f66621b.f66604a).f403205m;
            u2Var.f149718g = j0Var.f149615n;
            u2Var.f149719h = j0Var.f149616o;
            u2Var.f149720i = z17 ? j0Var.f149618q : "";
            u2Var.f149721j = z17 ? j0Var.f149619r : "";
        }
        final String strCa = Ca("jpg");
        w6.v(strCa);
        dm.l lVar = new dm.l();
        lVar.f214947d = "task_TranslateImageResultDownload";
        lVar.field_fullpath = strCa;
        lVar.field_fileType = 2;
        lVar.field_totalLen = j0Var.f149620s;
        lVar.field_aesKey = j0Var.f149619r;
        lVar.field_fileId = j0Var.f149618q;
        lVar.field_mediaId = j0Var.f149618q + i16;
        lVar.field_priority = 2;
        final long jCurrentTimeMillis2 = System.currentTimeMillis();
        hu0.m0 m0Var = new hu0.m0() { // from class: com.tencent.mm.plugin.scanner.p0$$a
            @Override // hu0.m0
            public final void a(hu0.j1 j1Var) {
                int iOrdinal = j1Var.f264993a.ordinal();
                o2 o2Var2 = o2Var;
                int i17 = i16;
                hu0.i1 i1Var = j1Var.f264993a;
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        m2.j("MicroMsg.PluginScanTranslation", "startTranslationSpr: event:%s  download cost: %s", i1Var.name(), String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2));
                        o2Var2.q5(i17, com.tencent.mm.sdk.platformtools.x.d0(strCa));
                        return;
                    } else if (iOrdinal != 10) {
                        return;
                    }
                }
                m2.j("MicroMsg.PluginScanTranslation", "startTranslationSpr: event:%s", i1Var.name());
                m2.j("MicroMsg.PluginScanTranslation", "startTranslationSpr post to ui: event:%s", i1Var.name());
                o2Var2.q5(i17, null);
            }
        };
        ((wv.f) ((xv.x) bv4.n0.c(xv.x.class))).ma(lVar, new WeakReference(m0Var));
        return m0Var;
    }
}
