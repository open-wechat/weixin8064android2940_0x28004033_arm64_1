package gc5;

import android.graphics.Point;
import com.tencent.mm.modelscan.ScanCodeInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes13.dex */
public final class g0 {
    public static final g0 P = new g0(new f0("scan"));
    public static final g0 Q = new g0(new f0("file"));
    public int A;
    public boolean B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public int f237352J;
    public int K;
    public int L;
    public String M;
    public Boolean N;
    public Boolean O;

    /* renamed from: a, reason: collision with root package name */
    public final f0 f237353a;

    /* renamed from: b, reason: collision with root package name */
    public final String f237354b;

    /* renamed from: c, reason: collision with root package name */
    public long f237355c;

    /* renamed from: d, reason: collision with root package name */
    public long f237356d;

    /* renamed from: e, reason: collision with root package name */
    public int f237357e;

    /* renamed from: f, reason: collision with root package name */
    public long f237358f;

    /* renamed from: g, reason: collision with root package name */
    public int f237359g;

    /* renamed from: h, reason: collision with root package name */
    public Point f237360h;

    /* renamed from: i, reason: collision with root package name */
    public Point f237361i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f237362j;

    /* renamed from: k, reason: collision with root package name */
    public String f237363k;

    /* renamed from: l, reason: collision with root package name */
    public List f237364l;

    /* renamed from: m, reason: collision with root package name */
    public ScanCodeInfo f237365m;

    /* renamed from: n, reason: collision with root package name */
    public int f237366n;

    /* renamed from: o, reason: collision with root package name */
    public String f237367o;

    /* renamed from: p, reason: collision with root package name */
    public String f237368p;

    /* renamed from: q, reason: collision with root package name */
    public final String f237369q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f237370r;

    /* renamed from: s, reason: collision with root package name */
    public int f237371s;

    /* renamed from: t, reason: collision with root package name */
    public int f237372t;

    /* renamed from: u, reason: collision with root package name */
    public int f237373u;

    /* renamed from: v, reason: collision with root package name */
    public long f237374v;

    /* renamed from: w, reason: collision with root package name */
    public long f237375w;

    /* renamed from: x, reason: collision with root package name */
    public int f237376x;

    /* renamed from: y, reason: collision with root package name */
    public int f237377y;

    /* renamed from: z, reason: collision with root package name */
    public int f237378z;

    public g0(f0 scanStats) {
        kotlin.jvm.internal.o.g(scanStats, "scanStats");
        this.f237353a = scanStats;
        this.f237354b = "decodeCost-" + scanStats.f237337a;
        this.f237355c = -1L;
        this.f237363k = "";
        this.f237367o = "";
        this.f237368p = "";
        this.f237369q = "";
        this.M = "";
    }

    public final void a(long j16, boolean z16) {
        m2.j("MicroMsg.ScanCodeReporter", "[" + this.f237354b + "] addScanTime: " + j16 + ", scanFrameCount: " + this.f237357e + ", tryHarder:" + z16, null);
        this.f237356d = this.f237356d + j16;
        this.f237357e = this.f237357e + 1;
        if (z16) {
            this.f237373u++;
            this.f237375w += j16;
        } else {
            this.f237372t++;
            this.f237374v += j16;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0518 A[PHI: r2
  0x0518: PHI (r2v72 int) = (r2v64 int), (r2v73 int) binds: [B:121:0x0514, B:117:0x0502] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0525  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0527  */
    /* JADX WARN: Type inference failed for: r22v0 */
    /* JADX WARN: Type inference failed for: r22v1, types: [int] */
    /* JADX WARN: Type inference failed for: r22v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(long r31) {
        /*
            Method dump skipped, instructions count: 1365
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gc5.g0.b(long):void");
    }

    public final String c() {
        f0 f0Var = this.f237353a;
        f0Var.f237340d = (f0Var.f237338b * 1.0f) / f0Var.f237339c;
        f0Var.f237343g = (f0Var.f237341e * 1.0f) / f0Var.f237342f;
        m2.j("MicroMsg.ScanCodeReporter", "scanStats(" + f0Var.f237337a + ") success: (total: %s, count: %s, avg: %s), all: (total: %s, count: %s, avg: %s)", Long.valueOf(f0Var.f237338b), Integer.valueOf(f0Var.f237339c), Float.valueOf(f0Var.f237340d), Float.valueOf(f0Var.f237341e), Integer.valueOf(f0Var.f237342f), Float.valueOf(f0Var.f237343g));
        String str = String.format("\u6210\u529f\u8017\u65f6\uff1a" + f0Var.f237340d + ", \u6b21\u6570\uff1a" + f0Var.f237339c + "\n\u5355\u5e27\u8017\u65f6\uff1a" + f0Var.f237343g + ", \u6b21\u6570\uff1a" + f0Var.f237342f, Arrays.copyOf(new Object[0], 0));
        kotlin.jvm.internal.o.f(str, "format(...)");
        f0Var.f237338b = 0L;
        f0Var.f237339c = 0;
        f0Var.f237341e = 0.0f;
        f0Var.f237342f = 0;
        return str;
    }

    public final void d() {
        this.f237370r = false;
        this.f237355c = -1L;
        this.f237356d = 0L;
        this.f237357e = 0;
        this.f237359g = 0;
        this.f237360h = null;
        this.f237361i = null;
        this.f237364l = null;
        this.f237358f = 0L;
        this.f237362j = false;
        this.f237367o = "";
        this.f237368p = "";
        this.f237371s = 0;
        this.f237376x = 0;
        this.G = 0;
        this.H = false;
        this.f237377y = 0;
        this.f237378z = 0;
        this.A = 0;
        this.B = false;
        this.C = 0;
        this.D = 0;
        this.E = 0;
        this.F = 0;
        this.f237372t = 0;
        this.f237373u = 0;
        this.f237374v = 0L;
        this.f237375w = 0L;
        this.f237352J = 0;
        this.K = 0;
        this.L = 0;
        this.I = false;
        this.f237365m = null;
        this.f237366n = 0;
        this.M = "";
        this.N = null;
        this.O = null;
        m2.j("MicroMsg.ScanCodeReporter", "reset", null);
    }

    public final void e(int i16, int i17) {
        m2.j("MicroMsg.ScanCodeReporter", "[" + this.f237354b + "] setDecodeImageSize (" + i16 + ", " + i17 + ')', null);
        this.f237361i = new Point(i16, i17);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(java.util.List r21, java.util.List r22, com.tencent.mm.modelscan.ScanCodeInfo r23) {
        /*
            Method dump skipped, instructions count: 771
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gc5.g0.f(java.util.List, java.util.List, com.tencent.mm.modelscan.ScanCodeInfo):void");
    }
}
