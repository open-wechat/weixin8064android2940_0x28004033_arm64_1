package androidx.compose.foundation.lazy.layout;

import android.view.Choreographer;
import android.view.View;
import j1.d4;
import j1.p4;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import o2.e2;
import o2.i2;
import o2.n0;

/* loaded from: classes12.dex */
public final class x implements d4, u, Runnable, Choreographer.FrameCallback {

    /* renamed from: q, reason: collision with root package name */
    public static long f6111q;

    /* renamed from: d, reason: collision with root package name */
    public final v f6112d;

    /* renamed from: e, reason: collision with root package name */
    public final i2 f6113e;

    /* renamed from: f, reason: collision with root package name */
    public final k f6114f;

    /* renamed from: g, reason: collision with root package name */
    public final View f6115g;

    /* renamed from: h, reason: collision with root package name */
    public final k1.i f6116h;

    /* renamed from: i, reason: collision with root package name */
    public long f6117i;

    /* renamed from: m, reason: collision with root package name */
    public long f6118m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f6119n;

    /* renamed from: o, reason: collision with root package name */
    public final Choreographer f6120o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f6121p;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public x(androidx.compose.foundation.lazy.layout.v r3, o2.i2 r4, androidx.compose.foundation.lazy.layout.k r5, android.view.View r6) {
        /*
            r2 = this;
            java.lang.String r0 = "prefetchState"
            kotlin.jvm.internal.o.g(r3, r0)
            java.lang.String r0 = "subcomposeLayoutState"
            kotlin.jvm.internal.o.g(r4, r0)
            java.lang.String r0 = "itemContentFactory"
            kotlin.jvm.internal.o.g(r5, r0)
            java.lang.String r0 = "view"
            kotlin.jvm.internal.o.g(r6, r0)
            r2.<init>()
            r2.f6112d = r3
            r2.f6113e = r4
            r2.f6114f = r5
            r2.f6115g = r6
            k1.i r3 = new k1.i
            r4 = 16
            androidx.compose.foundation.lazy.layout.w[] r4 = new androidx.compose.foundation.lazy.layout.w[r4]
            r5 = 0
            r3.<init>(r4, r5)
            r2.f6116h = r3
            android.view.Choreographer r3 = android.view.Choreographer.getInstance()
            r2.f6120o = r3
            long r3 = androidx.compose.foundation.lazy.layout.x.f6111q
            r0 = 0
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 != 0) goto L5a
            android.view.Display r3 = r6.getDisplay()
            boolean r4 = r6.isInEditMode()
            if (r4 != 0) goto L50
            if (r3 == 0) goto L50
            float r3 = r3.getRefreshRate()
            r4 = 1106247680(0x41f00000, float:30.0)
            int r4 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r4 < 0) goto L50
            goto L52
        L50:
            r3 = 1114636288(0x42700000, float:60.0)
        L52:
            r4 = 1000000000(0x3b9aca00, float:0.0047237873)
            float r4 = (float) r4
            float r4 = r4 / r3
            long r3 = (long) r4
            androidx.compose.foundation.lazy.layout.x.f6111q = r3
        L5a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.x.<init>(androidx.compose.foundation.lazy.layout.v, o2.i2, androidx.compose.foundation.lazy.layout.k, android.view.View):void");
    }

    @Override // j1.d4
    public void a() {
        ((p4) this.f6112d.f6106a).setValue(this);
        this.f6121p = true;
    }

    @Override // j1.d4
    public void c() {
    }

    @Override // j1.d4
    public void d() {
        this.f6121p = false;
        ((p4) this.f6112d.f6106a).setValue(null);
        this.f6115g.removeCallbacks(this);
        this.f6120o.removeFrameCallback(this);
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j16) {
        if (this.f6121p) {
            this.f6115g.post(this);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        long j16;
        k1.i iVarR;
        k1.i iVar = this.f6116h;
        boolean z16 = false;
        if (!iVar.i() && this.f6119n && this.f6121p) {
            View view = this.f6115g;
            if (view.getWindowVisibility() == 0) {
                long nanos = TimeUnit.MILLISECONDS.toNanos(view.getDrawingTime()) + f6111q;
                boolean z17 = false;
                while (iVar.j() && !z17) {
                    w wVar = (w) iVar.f285540d[z16 ? 1 : 0];
                    k kVar = this.f6114f;
                    l lVar = (l) kVar.f6088b.invoke();
                    if (!wVar.f6110d) {
                        int iE = lVar.e();
                        int i16 = wVar.f6107a;
                        if ((i16 < 0 || i16 >= iE) ? z16 ? 1 : 0 : true) {
                            if (wVar.f6109c == null) {
                                long jNanoTime = System.nanoTime();
                                if ((jNanoTime > nanos || jNanoTime + this.f6117i < nanos) ? true : z16 ? 1 : 0) {
                                    Object objC = lVar.c(i16);
                                    wVar.f6109c = this.f6113e.b(objC, kVar.a(i16, objC));
                                    long jNanoTime2 = System.nanoTime() - jNanoTime;
                                    long j17 = this.f6117i;
                                    if (j17 != 0) {
                                        long j18 = 4;
                                        jNanoTime2 = (jNanoTime2 / j18) + ((j17 / j18) * 3);
                                    }
                                    this.f6117i = jNanoTime2;
                                } else {
                                    z17 = true;
                                }
                            } else {
                                long jNanoTime3 = System.nanoTime();
                                if ((jNanoTime3 > nanos || this.f6118m + jNanoTime3 < nanos) ? true : z16 ? 1 : 0) {
                                    e2 e2Var = wVar.f6109c;
                                    kotlin.jvm.internal.o.d(e2Var);
                                    n0 n0Var = (n0) e2Var;
                                    q2.w wVar2 = (q2.w) ((LinkedHashMap) n0Var.f316016a.f316035h).get(n0Var.f316017b);
                                    int i17 = (wVar2 == null || (iVarR = wVar2.r()) == null) ? z16 ? 1 : 0 : iVarR.f285542f;
                                    int i18 = z16 ? 1 : 0;
                                    while (i18 < i17) {
                                        n0Var.a(i18, wVar.f6108b);
                                        i18++;
                                        nanos = nanos;
                                    }
                                    j16 = nanos;
                                    long jNanoTime4 = System.nanoTime() - jNanoTime3;
                                    long j19 = this.f6118m;
                                    if (j19 != 0) {
                                        long j26 = 4;
                                        jNanoTime4 = (jNanoTime4 / j26) + ((j19 / j26) * 3);
                                    }
                                    this.f6118m = jNanoTime4;
                                    z16 = false;
                                    iVar.m(0);
                                    z17 = z17;
                                } else {
                                    j16 = nanos;
                                    z17 = true;
                                }
                                nanos = j16;
                            }
                        }
                    }
                    j16 = nanos;
                    iVar.m(z16 ? 1 : 0);
                    z17 = z17;
                    nanos = j16;
                }
                if (z17) {
                    this.f6120o.postFrameCallback(this);
                    return;
                } else {
                    this.f6119n = z16;
                    return;
                }
            }
        }
        this.f6119n = false;
    }
}
