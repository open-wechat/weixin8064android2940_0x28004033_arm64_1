package mx3;

import android.text.TextUtils;
import com.tencent.mm.modelbase.c3;
import com.tencent.mm.modelimage.o2;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.v2;
import com.tencent.mm.plugin.sns.storage.w2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import nr3.f3;
import wq4.aa3;
import wq4.ba3;
import wq4.e03;
import wq4.f03;

/* loaded from: classes4.dex */
public class s1 {

    /* renamed from: f */
    public static final s1 f307637f = new s1();

    /* renamed from: a */
    public final com.tencent.mm.plugin.sns.storage.f0 f307638a;

    /* renamed from: b */
    public final com.tencent.mm.plugin.sns.storage.d0 f307639b;

    /* renamed from: c */
    public final Map f307640c;

    /* renamed from: d */
    public final w2 f307641d;

    /* renamed from: e */
    public final Map f307642e;

    public s1() {
        int i16 = l4.Y;
        SnsMethodCalculate.markStartTimeMs("getCanvasInfoStg", "com.tencent.mm.plugin.sns.model.SnsCore");
        rg0.j1.b().c();
        if (l4.Ca().f154660p == null) {
            l4.Ca().f154660p = new com.tencent.mm.plugin.sns.storage.f0(l4.Fa());
        }
        com.tencent.mm.plugin.sns.storage.f0 f0Var = l4.Ca().f154660p;
        SnsMethodCalculate.markEndTimeMs("getCanvasInfoStg", "com.tencent.mm.plugin.sns.model.SnsCore");
        this.f307638a = f0Var;
        SnsMethodCalculate.markStartTimeMs("getAdCanvasCacheInfoStg", "com.tencent.mm.plugin.sns.model.SnsCore");
        rg0.j1.b().c();
        if (l4.Ca().f154662r == null) {
            l4.Ca().f154662r = new com.tencent.mm.plugin.sns.storage.d0(l4.Fa());
        }
        com.tencent.mm.plugin.sns.storage.d0 d0Var = l4.Ca().f154662r;
        SnsMethodCalculate.markEndTimeMs("getAdCanvasCacheInfoStg", "com.tencent.mm.plugin.sns.model.SnsCore");
        this.f307639b = d0Var;
        this.f307640c = new ConcurrentHashMap();
        SnsMethodCalculate.markStartTimeMs("getUxCanvasInfoStg", "com.tencent.mm.plugin.sns.model.SnsCore");
        rg0.j1.b().c();
        if (l4.Ca().f154661q == null) {
            l4.Ca().f154661q = new w2(l4.Fa());
        }
        w2 w2Var = l4.Ca().f154661q;
        SnsMethodCalculate.markEndTimeMs("getUxCanvasInfoStg", "com.tencent.mm.plugin.sns.model.SnsCore");
        this.f307641d = w2Var;
        this.f307642e = new HashMap();
        new q3("OpenCanvasMgr").postDelayed(new n1(this), 5000L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r5v4, types: [int] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r7v3, types: [int] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v6 */
    public static final String a(long j16, String str, int i16, String str2, a aVar) {
        ?? G;
        ?? Ga;
        SnsMethodCalculate.markStartTimeMs("getAdCanvasCacheKey", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.OpenCanvasMgr");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(j16);
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        sb6.append(str);
        if (str2 == null) {
            str2 = "";
        }
        sb6.append(str2);
        String string = sb6.toString();
        if (aVar == null || !aVar.f307504d) {
            Ga = mu0.r.ga(6);
            G = o2.g();
        } else {
            Ga = 0;
            G = 0;
        }
        ?? sb7 = new StringBuilder("getAdCanvasCacheKey, supportH265 is ");
        sb7.append(Ga);
        sb7.append(", supportWebP is ");
        sb7.append(G);
        sb7.append(", adCanvasParams is ");
        sb7.append(aVar != null ? aVar.toString() : "");
        m2.j("OpenCanvasMgr", sb7.toString(), null);
        String strA = z2.a((string + Ga) + G);
        SnsMethodCalculate.markEndTimeMs("getAdCanvasCacheKey", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.OpenCanvasMgr");
        return strA;
    }

    public static s1 b() {
        SnsMethodCalculate.markStartTimeMs("getInstance", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.OpenCanvasMgr");
        SnsMethodCalculate.markEndTimeMs("getInstance", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.OpenCanvasMgr");
        return f307637f;
    }

    public static void e(long j16, int i16, int i17, int i18, String str, String str2, a aVar, r1 r1Var, c65.b bVar) {
        String str3;
        String str4;
        String str5;
        com.tencent.mm.modelbase.o oVarA;
        String str6;
        int i19;
        SnsMethodCalculate.markStartTimeMs("requestAdCanvasXmlFromNet", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.OpenCanvasMgr");
        try {
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            lVar.f66574a = new e03();
            lVar.f66575b = new f03();
            lVar.f66576c = "/cgi-bin/mmoc-bin/adplayinfo/get_adcanvasinfo";
            lVar.f66577d = z41.r.CTRL_INDEX;
            oVarA = lVar.a();
            e03 e03Var = (e03) oVarA.f66620a.f66594a;
            e03Var.f397808d = j16;
            e03Var.f397809e = str;
            e03Var.f397810f = i18;
            e03Var.f397811g = str2;
            if (f3.e() && (aVar == null || !aVar.f307504d)) {
                e03Var.f397814m = nr3.e.b();
            }
            if (aVar == null || TextUtils.isEmpty(aVar.f307505e)) {
                e03Var.f397815n = qs3.j.f();
            } else {
                String str7 = aVar.f307505e;
                if (str7 == null) {
                    str7 = "";
                }
                e03Var.f397815n = str7;
            }
            if (aVar != null && (i19 = aVar.f307506f) > 0) {
                e03Var.f397816o = i19;
            }
            str6 = e03Var.f397815n;
            StringBuilder sb6 = new StringBuilder("requestAdCanvasXmlFromNet, pageId=");
            sb6.append(j16);
            sb6.append(", preload=");
            sb6.append(i16);
            sb6.append(", source=");
            sb6.append(i18);
            sb6.append(", canvasDynamicInfo=");
            sb6.append(str2);
            sb6.append(", uxInfo=");
            sb6.append(str);
            sb6.append(", SupportCapability = ");
            sb6.append(e03Var.f397814m);
            sb6.append(", adCanvasParams = ");
            sb6.append(aVar == null ? "" : aVar.toString());
            m2.j("OpenCanvasMgr", sb6.toString(), null);
            str5 = "OpenCanvasMgr";
            str3 = "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.OpenCanvasMgr";
            str4 = "requestAdCanvasXmlFromNet";
        } catch (Throwable th6) {
            th = th6;
            str3 = "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.OpenCanvasMgr";
            str4 = "requestAdCanvasXmlFromNet";
            str5 = "OpenCanvasMgr";
        }
        try {
            c3.e(oVarA, new o1(j16, r1Var, str2, str, str6, i16, i17, i18, aVar), false, bVar);
        } catch (Throwable th7) {
            th = th7;
            m2.e(str5, "requestAdCanvasXmlFromNet, pageId=" + j16 + ", exp=" + th.toString(), null);
            SnsMethodCalculate.markEndTimeMs(str4, str3);
        }
        SnsMethodCalculate.markEndTimeMs(str4, str3);
    }

    public static void f(String str, String str2, int i16, q1 q1Var, c65.b bVar) {
        SnsMethodCalculate.markStartTimeMs("requestUxCanvasXmlFromNet", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.OpenCanvasMgr");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new aa3();
        lVar.f66575b = new ba3();
        lVar.f66576c = "/cgi-bin/mmux-bin/wxaapp/mmuxwxa_getofficialcanvasinfo";
        lVar.f66577d = 1890;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        aa3 aa3Var = (aa3) oVarA.f66620a.f66594a;
        aa3Var.f394564d = str;
        aa3Var.f394565e = str2;
        c3.e(oVarA, new p1(str, i16, q1Var, str2), false, bVar);
        SnsMethodCalculate.markEndTimeMs("requestUxCanvasXmlFromNet", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.OpenCanvasMgr");
    }

    /* JADX WARN: Code restructure failed: missing block: B:95:0x00a0, code lost:
    
        com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs("getAdCanvasXmlFromCache", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.OpenCanvasMgr");
     */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0141  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String c(long r19, int r21, int r22, int r23, int r24, java.lang.String r25, java.lang.String r26, mx3.a r27) {
        /*
            Method dump skipped, instructions count: 413
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: mx3.s1.c(long, int, int, int, int, java.lang.String, java.lang.String, mx3.a):java.lang.String");
    }

    public String d(String str, String str2, int i16, int i17) {
        String str3;
        String str4;
        SnsMethodCalculate.markStartTimeMs("openForUx", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.OpenCanvasMgr");
        m2.j("OpenCanvasMgr", "open pageId %s, canvasExt %s, preLoad %d", str, str2, Integer.valueOf(i16));
        if (x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("openForUx", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.OpenCanvasMgr");
            return "";
        }
        if (i17 != 1) {
            SnsMethodCalculate.markStartTimeMs("getUxXmlFromCache", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.OpenCanvasMgr");
            if (x8.K0(str2)) {
                str4 = str;
            } else {
                str4 = str + str2;
            }
            HashMap map = (HashMap) this.f307642e;
            if (map.containsKey(str4)) {
                str3 = (String) map.get(str4);
                SnsMethodCalculate.markEndTimeMs("getUxXmlFromCache", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.OpenCanvasMgr");
            } else {
                v2 v2Var = new v2();
                v2Var.field_canvasId = str;
                v2Var.field_canvasExt = str2;
                this.f307641d.get(v2Var, "canvasId", "canvasExt");
                if (TextUtils.isEmpty(v2Var.field_canvasXml)) {
                    SnsMethodCalculate.markEndTimeMs("getUxXmlFromCache", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.OpenCanvasMgr");
                    str3 = "";
                } else {
                    map.put(str4, v2Var.field_canvasXml);
                    str3 = v2Var.field_canvasXml;
                    SnsMethodCalculate.markEndTimeMs("getUxXmlFromCache", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.OpenCanvasMgr");
                }
            }
        } else {
            str3 = "";
        }
        if (i16 != 1) {
            SnsMethodCalculate.markEndTimeMs("openForUx", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.OpenCanvasMgr");
            return str3;
        }
        if (!TextUtils.isEmpty(str3)) {
            SnsMethodCalculate.markEndTimeMs("openForUx", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.OpenCanvasMgr");
            return str3;
        }
        f(str, str2, i16, null, null);
        SnsMethodCalculate.markEndTimeMs("openForUx", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.OpenCanvasMgr");
        return "";
    }

    public final String g(com.tencent.mm.plugin.sns.storage.c0 c0Var) {
        SnsMethodCalculate.markStartTimeMs("toLogStr", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.OpenCanvasMgr");
        if (c0Var == null) {
            SnsMethodCalculate.markEndTimeMs("toLogStr", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.OpenCanvasMgr");
            return "";
        }
        String str = "canvasId=" + c0Var.field_canvasId + ", source=" + c0Var.field_source + ", createTime=" + c0Var.field_createTime + ", dynamicInfo=" + c0Var.field_dynamicInfo + ", uxInfo=" + c0Var.field_uxInfo;
        SnsMethodCalculate.markEndTimeMs("toLogStr", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.OpenCanvasMgr");
        return str;
    }
}
