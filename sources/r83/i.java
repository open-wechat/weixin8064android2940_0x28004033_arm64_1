package r83;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import oh5.l;
import ph5.c1;

/* loaded from: classes13.dex */
public final class i {

    /* renamed from: a */
    public static final i f343381a = new i();

    /* renamed from: b */
    public static final h[] f343382b;

    /* renamed from: c */
    public static final Map f343383c;

    /* renamed from: d */
    public static final int[] f343384d;

    /* renamed from: e */
    public static long f343385e;

    /* renamed from: f */
    public static long f343386f;

    /* renamed from: g */
    public static long f343387g;

    /* renamed from: h */
    public static long f343388h;

    /* renamed from: i */
    public static int f343389i;

    static {
        h[] hVarArr = new h[5];
        for (int i16 = 0; i16 < 5; i16++) {
            hVarArr[i16] = new h(i16, 0L, 0);
        }
        f343382b = hVarArr;
        f343383c = c1.j(new l(0, 0), new l(1, 3), new l(2, 6), new l(3, 9), new l(4, 12));
        f343384d = new int[2];
    }

    public final void a(int i16, long j16) {
        h hVar = f343382b[i16];
        hVar.f343380c++;
        hVar.f343379b += j16;
    }

    public final void b(int i16) {
        if (f343389i == 0) {
            f343385e = System.currentTimeMillis();
        }
        if (i16 != f343389i) {
            int[] iArr = f343384d;
            if (i16 == 1) {
                iArr[0] = iArr[0] + 1;
                long jCurrentTimeMillis = System.currentTimeMillis() - f343385e;
                f343387g += jCurrentTimeMillis;
                f343386f += jCurrentTimeMillis;
            } else if (i16 == 2) {
                iArr[1] = iArr[1] + 1;
                long jCurrentTimeMillis2 = System.currentTimeMillis() - f343385e;
                f343388h += jCurrentTimeMillis2;
                f343386f += jCurrentTimeMillis2;
            }
            f343385e = System.currentTimeMillis();
            f343389i = i16;
        }
    }

    public final void c(int i16, long j16) {
        m2.j("MultitalkReportHelper", "report avg key: " + i16 + " value: " + j16, null);
        g0.INSTANCE.m(com.tencent.mm.plugin.appbrand.jsapi.game.f.CTRL_INDEX, i16, i16 + 1, (int) j16, false);
    }

    public final void d() {
        h[] hVarArr = f343382b;
        for (int i16 = 0; i16 < 5; i16++) {
            h hVar = hVarArr[i16];
            hVar.f343379b = 0L;
            hVar.f343380c = 0;
        }
        int[] iArr = f343384d;
        int length = iArr.length;
        for (int i17 = 0; i17 < length; i17++) {
            iArr[i17] = 0;
        }
        f343385e = 0L;
        f343386f = 0L;
        f343388h = 0L;
        f343387g = 0L;
        f343389i = 0;
    }
}
