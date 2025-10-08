package y42;

import android.os.SystemClock;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import t42.z7;
import wq4.it3;
import wq4.l71;

/* loaded from: classes2.dex */
public final class l0 {
    public boolean A;
    public int B;
    public boolean C;
    public boolean D;
    public int E;
    public int F;
    public boolean G;
    public boolean H;
    public Integer I;

    /* renamed from: J, reason: collision with root package name */
    public z7 f429606J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public com.tencent.mm.plugin.lite.s R;
    public y0 S;
    public final ArrayList T;
    public final HashMap U;
    public final HashMap V;
    public final HashMap W;
    public final HashMap X;
    public final ArrayList Y;
    public Map Z;

    /* renamed from: a, reason: collision with root package name */
    public final FinderJumpInfo f429607a;

    /* renamed from: a0, reason: collision with root package name */
    public final ArrayList f429608a0;

    /* renamed from: b, reason: collision with root package name */
    public long f429609b;

    /* renamed from: b0, reason: collision with root package name */
    public final ArrayList f429610b0;

    /* renamed from: c, reason: collision with root package name */
    public it3 f429611c;

    /* renamed from: c0, reason: collision with root package name */
    public Map f429612c0;

    /* renamed from: d, reason: collision with root package name */
    public b52.h f429613d;

    /* renamed from: d0, reason: collision with root package name */
    public l71 f429614d0;

    /* renamed from: e, reason: collision with root package name */
    public final Object f429615e;

    /* renamed from: f, reason: collision with root package name */
    public BaseFinderFeed f429616f;

    /* renamed from: g, reason: collision with root package name */
    public long f429617g;

    /* renamed from: h, reason: collision with root package name */
    public k0 f429618h;

    /* renamed from: i, reason: collision with root package name */
    public String f429619i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f429620j;

    /* renamed from: k, reason: collision with root package name */
    public b32.s1 f429621k;

    /* renamed from: l, reason: collision with root package name */
    public String f429622l;

    /* renamed from: m, reason: collision with root package name */
    public j11.w0 f429623m;

    /* renamed from: n, reason: collision with root package name */
    public int f429624n;

    /* renamed from: o, reason: collision with root package name */
    public String f429625o;

    /* renamed from: p, reason: collision with root package name */
    public String f429626p;

    /* renamed from: q, reason: collision with root package name */
    public int f429627q;

    /* renamed from: r, reason: collision with root package name */
    public int f429628r;

    /* renamed from: s, reason: collision with root package name */
    public int f429629s;

    /* renamed from: t, reason: collision with root package name */
    public long f429630t;

    /* renamed from: u, reason: collision with root package name */
    public int f429631u;

    /* renamed from: v, reason: collision with root package name */
    public int f429632v;

    /* renamed from: w, reason: collision with root package name */
    public int f429633w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f429634x;

    /* renamed from: y, reason: collision with root package name */
    public int f429635y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f429636z;

    public l0(FinderJumpInfo jumpInfo) {
        kotlin.jvm.internal.o.g(jumpInfo, "jumpInfo");
        this.f429607a = jumpInfo;
        this.f429609b = SystemClock.elapsedRealtime();
        this.f429615e = new Object();
        this.f429626p = "";
        this.f429629s = -1;
        this.C = true;
        this.T = new ArrayList();
        this.U = new HashMap();
        this.V = new HashMap();
        this.W = new HashMap();
        this.X = new HashMap();
        this.Y = new ArrayList();
        this.f429608a0 = new ArrayList();
        this.f429610b0 = new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a() {
        /*
            r5 = this;
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r0 = r5.f429616f
            boolean r1 = r0 instanceof sf2.f1
            r2 = 0
            if (r1 == 0) goto L7e
            int r1 = r5.f429628r
            r3 = 23
            if (r1 == r3) goto L11
            r3 = 29
            if (r1 != r3) goto L7e
        L11:
            boolean r1 = r0 instanceof sf2.f1
            r3 = 0
            if (r1 == 0) goto L19
            sf2.f1 r0 = (sf2.f1) r0
            goto L1a
        L19:
            r0 = r3
        L1a:
            r1 = 1
            if (r0 == 0) goto L23
            boolean r0 = r0.f355342m
            if (r0 != r1) goto L23
            r0 = r1
            goto L24
        L23:
            r0 = r2
        L24:
            if (r0 == 0) goto L44
            t42.z7 r0 = r5.f429606J
            if (r0 == 0) goto L30
            boolean r0 = r0.f361405b
            if (r0 != r1) goto L30
            r0 = r1
            goto L31
        L30:
            r0 = r2
        L31:
            if (r0 != 0) goto L44
            wq4.l71 r0 = r5.f429614d0
            if (r0 == 0) goto L3f
            int r0 = r0.getInteger(r2)
            if (r0 != r1) goto L3f
            r0 = r1
            goto L40
        L3f:
            r0 = r2
        L40:
            if (r0 == 0) goto L44
            r0 = r1
            goto L45
        L44:
            r0 = r2
        L45:
            if (r0 != 0) goto L7d
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r0 = r5.f429616f
            boolean r4 = r0 instanceof sf2.f1
            if (r4 == 0) goto L50
            r3 = r0
            sf2.f1 r3 = (sf2.f1) r3
        L50:
            if (r3 == 0) goto L58
            boolean r0 = r3.f355342m
            if (r0 != 0) goto L58
            r0 = r1
            goto L59
        L58:
            r0 = r2
        L59:
            if (r0 == 0) goto L7a
            t42.z7 r0 = r5.f429606J
            if (r0 == 0) goto L65
            boolean r0 = r0.f361405b
            if (r0 != r1) goto L65
            r0 = r1
            goto L66
        L65:
            r0 = r2
        L66:
            if (r0 != 0) goto L7a
            wq4.l71 r0 = r5.f429614d0
            if (r0 == 0) goto L75
            int r0 = r0.getInteger(r2)
            r3 = 2
            if (r0 != r3) goto L75
            r0 = r1
            goto L76
        L75:
            r0 = r2
        L76:
            if (r0 == 0) goto L7a
            r0 = r1
            goto L7b
        L7a:
            r0 = r2
        L7b:
            if (r0 == 0) goto L7e
        L7d:
            r2 = r1
        L7e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: y42.l0.a():boolean");
    }

    public final void b(l0 oldInfo) {
        kotlin.jvm.internal.o.g(oldInfo, "oldInfo");
        com.tencent.mm.sdk.platformtools.m2.j("FinderJumpInfoEx", "fillCarouselData: jumpId=" + this.f429607a.getJump_id(), null);
        this.U.putAll(oldInfo.U);
        this.V.putAll(oldInfo.V);
        this.W.putAll(oldInfo.W);
        this.X.putAll(oldInfo.X);
    }

    public final ArrayList c() {
        return this.f429608a0;
    }

    public final FinderJumpInfo d() {
        return this.f429607a;
    }

    public final z7 e() {
        return this.f429606J;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l0) && kotlin.jvm.internal.o.b(this.f429607a, ((l0) obj).f429607a);
    }

    public int hashCode() {
        return this.f429607a.hashCode();
    }

    public String toString() {
        return "FinderJumpInfoEx(jumpInfo=" + this.f429607a + ')';
    }
}
