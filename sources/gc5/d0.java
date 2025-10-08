package gc5;

import android.graphics.Point;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.qbar.WxQbarNative$QBarReportMsg;
import go3.a2;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes13.dex */
public class d0 {
    public static final d0 F = new d0();
    public static final d0 G = new d0();

    /* renamed from: g */
    public String f237305g;

    /* renamed from: h */
    public String f237306h;

    /* renamed from: i */
    public String f237307i;

    /* renamed from: j */
    public int f237308j;

    /* renamed from: k */
    public int f237309k;

    /* renamed from: l */
    public String f237310l;

    /* renamed from: n */
    public int f237312n;

    /* renamed from: o */
    public int f237313o;

    /* renamed from: u */
    public boolean f237319u;

    /* renamed from: v */
    public String f237320v;

    /* renamed from: w */
    public float f237321w;

    /* renamed from: x */
    public int f237322x;

    /* renamed from: y */
    public int f237323y;

    /* renamed from: a */
    public long f237299a = 0;

    /* renamed from: b */
    public boolean f237300b = false;

    /* renamed from: c */
    public int f237301c = 0;

    /* renamed from: d */
    public long f237302d = 0;

    /* renamed from: e */
    public int f237303e = -1;

    /* renamed from: f */
    public Point f237304f = null;

    /* renamed from: m */
    public int f237311m = 0;

    /* renamed from: p */
    public int f237314p = 0;

    /* renamed from: q */
    public int f237315q = 0;

    /* renamed from: r */
    public float f237316r = 1.0f;

    /* renamed from: s */
    public long f237317s = 0;

    /* renamed from: t */
    public boolean f237318t = false;

    /* renamed from: z */
    public int f237324z = 0;
    public int A = 0;
    public String B = "";
    public String C = "";
    public String D = "";
    public final Object E = new Object();

    public void a() {
        synchronized (this.E) {
            if (this.f237318t) {
                m2.j("MicroMsg.QBarEngineReporter", "doReport, already report", null);
                return;
            }
            int iE = a2.e();
            boolean z16 = wc5.a.f390552n;
            boolean z17 = wc5.a.f390551m;
            Object[] objArr = new Object[27];
            objArr[0] = Integer.valueOf(this.f237301c);
            objArr[1] = Long.valueOf(this.f237299a);
            objArr[2] = Long.valueOf(this.f237302d);
            objArr[3] = Integer.valueOf(this.f237303e);
            objArr[4] = this.f237304f;
            objArr[5] = 0;
            objArr[6] = Boolean.valueOf(this.f237300b);
            objArr[7] = this.f237305g;
            objArr[8] = this.f237306h;
            objArr[9] = this.f237307i;
            objArr[10] = Integer.valueOf(this.f237308j);
            objArr[11] = Integer.valueOf(this.f237309k);
            objArr[12] = this.f237310l;
            objArr[13] = Integer.valueOf(!x8.K0(this.f237306h) ? this.f237306h.length() : 0);
            objArr[14] = "0";
            objArr[15] = Integer.valueOf(this.f237313o);
            objArr[16] = Integer.valueOf(this.f237314p);
            objArr[17] = Integer.valueOf(this.f237315q);
            objArr[18] = Long.valueOf(this.f237317s);
            objArr[19] = Float.valueOf(this.f237316r);
            objArr[20] = 0;
            objArr[21] = Integer.valueOf(iE);
            objArr[22] = this.B;
            objArr[23] = this.C;
            objArr[24] = Integer.valueOf(z16 ? 1 : 0);
            objArr[25] = Integer.valueOf(z17 ? 1 : 0);
            objArr[26] = this.D;
            m2.j("MicroMsg.QBarEngineReporter", "doReport, scanTotalFrames: %s, totalScanTime: %s, scanSuccessTime: %s, scanScene: %s, scanResolution: %s, retryCount: %s, scanSuccess: %s, decodeTypeName: %s, dataContent: %s, dataCharSet: %s, qrCodeVersion: %s, pyramidLv: %s, binarizerMethod: %s,dataContentLen: %d,zoomLog: %s,lightMode: %d, tabType: %d,zoomCount: %s, zoomLastCostTime: %s, totalZoomFactor: %s, waitingFrame: %s, qbarBackend:%d, tabSession:%s, scanSession:%s, qBarOptDet:%s, qBarOptSr:%s, callSnapShot:%s", objArr);
            String str = "";
            if (this.f237304f != null) {
                str = this.f237304f.x + "x" + this.f237304f.y;
            }
            boolean z18 = this.f237300b;
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr2 = new Object[42];
            objArr2[0] = Integer.valueOf(this.f237301c);
            objArr2[1] = Long.valueOf(this.f237299a);
            objArr2[2] = Long.valueOf(this.f237302d);
            objArr2[3] = Integer.valueOf(this.f237303e);
            objArr2[4] = str;
            objArr2[5] = 0;
            objArr2[6] = Integer.valueOf(this.f237300b ? 0 : 1);
            objArr2[7] = this.f237305g;
            objArr2[8] = "";
            objArr2[9] = this.f237307i;
            objArr2[10] = Integer.valueOf(this.f237308j);
            objArr2[11] = Integer.valueOf(this.f237309k);
            objArr2[12] = this.f237310l;
            objArr2[13] = Integer.valueOf(!x8.K0(this.f237306h) ? this.f237306h.length() : 0);
            objArr2[14] = "0";
            objArr2[15] = Integer.valueOf(this.f237313o);
            objArr2[16] = Integer.valueOf(this.f237319u ? 1 : 0);
            objArr2[17] = 0;
            objArr2[18] = "";
            objArr2[19] = Integer.valueOf(this.f237311m);
            objArr2[20] = Integer.valueOf(this.f237312n);
            objArr2[21] = 0;
            objArr2[22] = "";
            objArr2[23] = this.f237320v;
            objArr2[24] = Integer.valueOf((int) (this.f237321w * 10.0f));
            objArr2[25] = Integer.valueOf(this.f237322x);
            objArr2[26] = Integer.valueOf(this.f237323y);
            objArr2[27] = Integer.valueOf(this.f237324z);
            objArr2[28] = Integer.valueOf(this.A);
            objArr2[29] = Integer.valueOf(this.f237314p);
            objArr2[30] = Integer.valueOf(this.f237311m);
            objArr2[31] = Integer.valueOf(this.f237315q);
            objArr2[32] = Long.valueOf(this.f237317s);
            objArr2[33] = Integer.valueOf((int) (this.f237316r * 100.0f));
            objArr2[34] = 0;
            objArr2[35] = Integer.valueOf(iE);
            objArr2[36] = this.B;
            objArr2[37] = this.C;
            objArr2[38] = Integer.valueOf(z16 ? 1 : 0);
            objArr2[39] = Integer.valueOf(z17 ? 1 : 0);
            objArr2[40] = this.D;
            objArr2[41] = 0L;
            g0Var.c(13233, objArr2);
            this.f237318t = true;
        }
    }

    public void b(String str, String str2, String str3, WxQbarNative$QBarReportMsg wxQbarNative$QBarReportMsg, int i16, int i17, List list) {
        this.f237305g = str;
        this.f237306h = str2;
        this.f237307i = str3;
        this.f237311m = i16;
        this.f237312n = i17;
        if (wxQbarNative$QBarReportMsg != null) {
            this.f237308j = wxQbarNative$QBarReportMsg.qrcodeVersion;
            this.f237309k = wxQbarNative$QBarReportMsg.pyramidLv;
            this.f237310l = wxQbarNative$QBarReportMsg.binaryMethod;
            this.f237320v = wxQbarNative$QBarReportMsg.scaleList;
            this.f237321w = wxQbarNative$QBarReportMsg.decodeScale;
            this.f237322x = wxQbarNative$QBarReportMsg.detectTime;
            this.f237323y = wxQbarNative$QBarReportMsg.srTime;
        }
        this.f237324z = 0;
        this.A = 0;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                WxQbarNative$QBarReportMsg wxQbarNative$QBarReportMsg2 = (WxQbarNative$QBarReportMsg) it.next();
                if (wxQbarNative$QBarReportMsg2.inWhiteList) {
                    this.f237324z++;
                } else if (wxQbarNative$QBarReportMsg2.inBlackList) {
                    this.A++;
                }
            }
        }
        m2.j("MicroMsg.QBarEngineReporter", "setDecodeResult, decodeTypeName: %s, dataContent: %s, dataCharSet: %s, qrCodeVersion: %s, pyramidLv: %s, binarizerMethod: %s, resultSize %d, isFilterResult %d,scaleList %s,decodeScale %f,detectTime %d,srTime %d, whiteListHit %d, blackListHit %d", str, str2, str3, Integer.valueOf(this.f237308j), Integer.valueOf(this.f237309k), this.f237310l, Integer.valueOf(i16), Integer.valueOf(i17), this.f237320v, Float.valueOf(this.f237321w), Integer.valueOf(this.f237322x), Integer.valueOf(this.f237323y), Integer.valueOf(this.f237324z), Integer.valueOf(this.A));
    }
}
