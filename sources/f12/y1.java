package f12;

import android.os.Handler;
import android.os.Looper;
import android.os.MessageQueue;
import android.view.FrameMetrics;
import android.view.Window;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes14.dex */
public final class y1 implements Window.OnFrameMetricsAvailableListener {
    public int A;
    public int B;
    public int C;

    /* renamed from: a, reason: collision with root package name */
    public final String f225629a;

    /* renamed from: b, reason: collision with root package name */
    public final String f225630b;

    /* renamed from: c, reason: collision with root package name */
    public final WeakReference f225631c;

    /* renamed from: d, reason: collision with root package name */
    public final Handler f225632d;

    /* renamed from: e, reason: collision with root package name */
    public final long f225633e;

    /* renamed from: f, reason: collision with root package name */
    public final long f225634f;

    /* renamed from: g, reason: collision with root package name */
    public v1 f225635g;

    /* renamed from: h, reason: collision with root package name */
    public long f225636h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f225637i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f225638j;

    /* renamed from: k, reason: collision with root package name */
    public int f225639k;

    /* renamed from: l, reason: collision with root package name */
    public int f225640l;

    /* renamed from: m, reason: collision with root package name */
    public long f225641m;

    /* renamed from: n, reason: collision with root package name */
    public long f225642n;

    /* renamed from: o, reason: collision with root package name */
    public androidx.lifecycle.f f225643o;

    /* renamed from: p, reason: collision with root package name */
    public WeakReference f225644p;

    /* renamed from: q, reason: collision with root package name */
    public MessageQueue.IdleHandler f225645q;

    /* renamed from: r, reason: collision with root package name */
    public final int[] f225646r;

    /* renamed from: s, reason: collision with root package name */
    public final int[] f225647s;

    /* renamed from: t, reason: collision with root package name */
    public int f225648t;

    /* renamed from: u, reason: collision with root package name */
    public int f225649u;

    /* renamed from: v, reason: collision with root package name */
    public int f225650v;

    /* renamed from: w, reason: collision with root package name */
    public int f225651w;

    /* renamed from: x, reason: collision with root package name */
    public int f225652x;

    /* renamed from: y, reason: collision with root package name */
    public long f225653y;

    /* renamed from: z, reason: collision with root package name */
    public int f225654z;

    public y1(String scene, String commentScene, WeakReference windowRef, Handler handler, long j16, long j17) {
        kotlin.jvm.internal.o.g(scene, "scene");
        kotlin.jvm.internal.o.g(commentScene, "commentScene");
        kotlin.jvm.internal.o.g(windowRef, "windowRef");
        kotlin.jvm.internal.o.g(handler, "handler");
        this.f225629a = scene;
        this.f225630b = commentScene;
        this.f225631c = windowRef;
        this.f225632d = handler;
        this.f225633e = j16;
        this.f225634f = j17;
        this.f225637i = new ArrayList();
        this.f225646r = new int[5];
        this.f225647s = new int[5];
    }

    public final void a(String str, v1 v1Var) {
        int i16 = v1Var.f225612g;
        int i17 = v1Var.f225606a;
        if (i16 != i17 || v1Var.b() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.s("FinderLiveFpsService", "addFrameInfo: can't record frame, source=" + str + ", fps=" + v1Var.b() + ", start=" + i17 + ", end=" + v1Var.f225612g + ", task=" + this, null);
            return;
        }
        ArrayList arrayList = this.f225637i;
        boolean z16 = false;
        boolean z17 = arrayList.size() >= 500;
        v1 v1Var2 = (v1) ph5.n0.i0(arrayList);
        if (v1Var2 != null) {
            int i18 = v1Var2.f225606a;
            boolean z18 = i18 != i17;
            if (z18) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveFpsService", "addFrameInfo: refresh rate change, old=" + i18 + ", new=" + i17, null);
            }
            z16 = z18;
        }
        if (z17 || z16) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(arrayList);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveFpsService", "addFrameInfo: calculate frame data, source=" + str + ", outOfSize=" + z17 + ", refreshRateChange=" + z16 + ", size=" + arrayList2.size(), null);
            arrayList.clear();
            ah0.v.N("FinderLiveFpsService", new w1(this, arrayList2));
        }
        arrayList.add(v1Var);
    }

    public final void b(List list) {
        int[] iArr;
        int[] iArr2;
        kotlin.jvm.internal.o.g(list, "list");
        if (list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        long j16 = 0;
        int i16 = 0;
        int i17 = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            iArr = this.f225647s;
            iArr2 = this.f225646r;
            if (!zHasNext) {
                break;
            }
            v1 v1Var = (v1) it.next();
            if (v1Var.b() > 0) {
                int i18 = this.f225639k;
                int i19 = v1Var.f225606a;
                if (i19 > i18) {
                    this.f225639k = i19;
                }
                if (i19 < this.f225640l) {
                    this.f225640l = i19;
                }
                i17 = i19 < 60 ? 60 : i19;
                i16 += v1Var.f225611f;
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                long millis = j16 + timeUnit.toMillis(v1Var.f225609d - v1Var.f225610e);
                this.f225653y += timeUnit.toMillis(v1Var.f225609d - v1Var.f225610e);
                this.f225654z += v1Var.f225611f;
                int i26 = iArr2[4];
                int[] iArr3 = v1Var.f225613h;
                iArr2[4] = i26 + iArr3[4];
                iArr2[3] = iArr2[3] + iArr3[3];
                iArr2[2] = iArr2[2] + iArr3[2];
                iArr2[1] = iArr2[1] + iArr3[1];
                iArr2[0] = iArr2[0] + iArr3[0];
                int i27 = iArr[4];
                int[] iArr4 = v1Var.f225614i;
                iArr[4] = i27 + iArr4[4];
                iArr[3] = iArr[3] + iArr4[3];
                iArr[2] = iArr[2] + iArr4[2];
                iArr[1] = iArr[1] + iArr4[1];
                iArr[0] = iArr[0] + iArr4[0];
                j16 = millis;
            }
        }
        this.f225650v = (int) ((this.f225654z * 1000) / this.f225653y);
        int i28 = this.A + 1;
        this.A = i28;
        long j17 = (i16 * 1000) / j16;
        int i29 = this.B + ((int) ((j17 * 60.0f) / i17));
        this.B = i29;
        this.f225651w = i29 / i28;
        int i36 = (int) j17;
        int i37 = this.C + (i36 <= 60 ? i36 : 60);
        this.C = i37;
        this.f225652x = i37 / i28;
        this.f225648t = iArr2[1] + iArr2[2] + iArr2[3] + iArr2[4];
        this.f225649u = iArr[1] + iArr[2] + iArr[3] + iArr[4];
    }

    @Override // android.view.Window.OnFrameMetricsAvailableListener
    public void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i16) {
        kotlin.jvm.internal.o.g(window, "window");
        kotlin.jvm.internal.o.g(frameMetrics, "frameMetrics");
        long metric = frameMetrics.getMetric(10);
        v1 v1Var = this.f225635g;
        if (v1Var == null) {
            v1Var = new v1(ri2.k.a(window));
            v1Var.f225607b = metric;
            this.f225635g = v1Var;
            this.f225636h = 0L;
        }
        long j16 = v1Var.f225608c;
        if (1 <= j16 && j16 < metric) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveFpsService", "onFrameMetricsAvailable: has finished, frameInfo=" + v1Var + ", currFrameInfo=" + this.f225635g, null);
            this.f225635g = null;
            return;
        }
        v1Var.f225611f++;
        if (v1Var.f225610e == 0) {
            v1Var.f225610e = metric;
            MessageQueue.IdleHandler idleHandler = this.f225645q;
            if (idleHandler != null) {
                Looper.getMainLooper().getQueue().removeIdleHandler(idleHandler);
                this.f225645q = null;
            }
            x1 x1Var = new x1(this);
            this.f225645q = x1Var;
            Looper.getMainLooper().getQueue().addIdleHandler(x1Var);
        }
        long metric2 = frameMetrics.getMetric(0) + frameMetrics.getMetric(1) + frameMetrics.getMetric(2) + frameMetrics.getMetric(3) + frameMetrics.getMetric(4) + frameMetrics.getMetric(5);
        long j17 = v1Var.f225615j;
        v1Var.f225609d = (((metric2 / j17) + 1) * j17) + metric;
        long j18 = this.f225636h;
        if (j18 > 0) {
            int millis = ((int) (TimeUnit.NANOSECONDS.toMillis(metric - j18) / 16)) - 1;
            if (millis > 0) {
                v1Var.a(millis);
            }
        } else {
            int millis2 = ((int) (TimeUnit.NANOSECONDS.toMillis(metric2) / 16)) - 1;
            if (millis2 > 0) {
                v1Var.a(millis2);
            }
        }
        this.f225636h = metric;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("[scene=");
        sb6.append(this.f225629a);
        sb6.append(", commentScene=");
        sb6.append(this.f225630b);
        sb6.append(", originFps=");
        sb6.append(this.f225650v);
        sb6.append(", averageFps=");
        sb6.append(this.f225651w);
        sb6.append(", limitFps=");
        sb6.append(this.f225652x);
        sb6.append(", dropCntSum=");
        sb6.append(this.f225648t);
        sb6.append(", dropFrameSum=");
        sb6.append(this.f225649u);
        sb6.append(", totalFrameCount=");
        sb6.append(this.f225654z);
        sb6.append(", totalRefreshDuration=");
        sb6.append(this.f225653y);
        sb6.append(", stayDuration=");
        long j16 = this.f225642n;
        long j17 = this.f225641m;
        sb6.append(j16 > j17 ? j16 - j17 : 0L);
        sb6.append(", feedId=");
        sb6.append(ah0.v.t(this.f225633e));
        sb6.append(", liveId=");
        sb6.append(ah0.v.t(this.f225634f));
        return sb6.toString();
    }
}
