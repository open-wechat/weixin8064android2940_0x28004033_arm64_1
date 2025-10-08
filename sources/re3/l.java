package re3;

import android.os.Environment;
import android.os.Looper;
import android.os.SystemClock;
import com.tencent.mm.app.l2;
import com.tencent.mm.app.p2;
import com.tencent.mm.pluginsdk.model.m3;
import com.tencent.mm.pluginsdk.model.n3;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import tq4.lf;

/* loaded from: classes11.dex */
public final class l implements l2, m3, p2 {

    /* renamed from: d */
    public final AtomicInteger f344651d = new AtomicInteger();

    /* renamed from: e */
    public final AtomicInteger f344652e = new AtomicInteger();

    /* renamed from: f */
    public final ConcurrentHashMap f344653f = new ConcurrentHashMap();

    /* renamed from: g */
    public final boolean f344654g;

    /* renamed from: h */
    public final ConcurrentHashMap f344655h;

    /* renamed from: i */
    public final ConcurrentHashMap f344656i;

    /* renamed from: m */
    public final AtomicLong f344657m;

    /* renamed from: n */
    public final AtomicLong f344658n;

    /* renamed from: o */
    public final AtomicLong f344659o;

    /* renamed from: p */
    public final AtomicLong f344660p;

    /* renamed from: q */
    public final AtomicLong f344661q;

    /* renamed from: r */
    public final AtomicLong f344662r;

    /* renamed from: s */
    public final int[] f344663s;

    /* renamed from: t */
    public final k f344664t;

    /* renamed from: u */
    public final i f344665u;

    /* renamed from: v */
    public final j f344666v;

    /* renamed from: w */
    public long f344667w;

    /* renamed from: x */
    public long f344668x;

    /* renamed from: y */
    public final e4 f344669y;

    static {
        oh5.h.a(d.f344638d);
    }

    public l() {
        int i16 = (lf.f366627h || lf.f366629j) ? qy1.d.g().i("clicfg_threadpool_profiler_report_release", 10, true, true) : qy1.d.g().i("clicfg_threadpool_profiler_report_alpha", 100000, true, true);
        int iNextInt = new Random().nextInt(100000);
        boolean z16 = i16 >= iNextInt;
        m2.j("ThreadPool.Profiler", "[isNeedReport] rand=" + i16 + " test=" + iNextInt + " isEnable=" + z16 + " isRelease=" + lf.f366627h + " isTest=" + lf.f366629j, null);
        this.f344654g = z16;
        this.f344655h = new ConcurrentHashMap();
        this.f344656i = new ConcurrentHashMap(100);
        new ConcurrentHashMap(100);
        this.f344657m = new AtomicLong();
        this.f344658n = new AtomicLong();
        this.f344659o = new AtomicLong();
        this.f344660p = new AtomicLong();
        this.f344661q = new AtomicLong();
        this.f344662r = new AtomicLong();
        this.f344663s = new int[2];
        this.f344664t = new k(this);
        this.f344665u = new i(this);
        this.f344666v = new j(this);
        new HashMap();
        new ArrayList();
        try {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(Environment.getExternalStorageDirectory().getPath());
            String str = File.separator;
            sb6.append(str);
            sb6.append(Environment.DIRECTORY_PICTURES);
            sb6.append(str);
            sb6.append("Screenshots");
            sb6.append(str);
            String string = sb6.toString();
            String str2 = Environment.getExternalStorageDirectory().getPath() + str + Environment.DIRECTORY_DCIM + str + "Screenshots" + str;
            new n3(string, this);
            new n3(str2, this);
        } catch (Throwable th6) {
            vi.j.d("ThreadPool.Profiler", th6, "", new Object[0]);
        }
        SystemClock.uptimeMillis();
        SystemClock.currentThreadTimeMillis();
        this.f344669y = new e4(ee5.b.a("ThreadPool.Profiler"), (d4) new g(this), true);
        Looper.getMainLooper().getThread().getId();
    }

    @Override // com.tencent.mm.pluginsdk.model.m3
    public void a(String str) {
    }

    /* JADX WARN: Removed duplicated region for block: B:378:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x0525 A[LOOP:11: B:397:0x051f->B:399:0x0525, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:402:0x053e A[Catch: Exception -> 0x05e4, TryCatch #5 {Exception -> 0x05e4, blocks: (B:400:0x0531, B:402:0x053e, B:406:0x0566, B:407:0x0570, B:409:0x0576, B:411:0x057e, B:412:0x05d9, B:413:0x05dd, B:414:0x05de), top: B:432:0x0531 }] */
    @Override // com.tencent.mm.app.p2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(boolean r31) {
        /*
            Method dump skipped, instructions count: 1525
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: re3.l.b(boolean):void");
    }

    public final void c() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (jUptimeMillis - this.f344667w < 300000) {
            return;
        }
        j jVar = this.f344666v;
        jVar.getClass();
        try {
            for (Map.Entry entry : new HashMap(jVar.f344649a.f344655h).entrySet()) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append("~~~ ");
                sb6.append((String) entry.getKey());
                sb6.append(" state=");
                f fVar = (f) entry.getValue();
                sb6.append(fVar != null ? fVar.f344643d : null);
                sb6.append(" pool=");
                f fVar2 = (f) entry.getValue();
                sb6.append(fVar2 != null ? fVar2.f344644e : null);
                sb6.append(" start@=");
                f fVar3 = (f) entry.getValue();
                sb6.append(fVar3 != null ? Long.valueOf(fVar3.f344640a) : null);
                sb6.append("ms delay=");
                f fVar4 = (f) entry.getValue();
                sb6.append(fVar4 != null ? Long.valueOf(fVar4.f344641b) : null);
                sb6.append("ms run@=");
                f fVar5 = (f) entry.getValue();
                sb6.append(fVar5 != null ? Long.valueOf(fVar5.f344642c) : null);
                m2.j("ThreadPool.Execute", sb6.toString(), null);
            }
        } catch (Throwable th6) {
            m2.n("ThreadPool.Profiler", th6, "", new Object[0]);
        }
        this.f344667w = jUptimeMillis;
    }

    public final void d() {
        StringBuilder sb6 = new StringBuilder("[dumpThreadPool]\n averageUITime=");
        AtomicLong atomicLong = this.f344662r;
        sb6.append((this.f344660p.get() * 1.0f) / atomicLong.get());
        sb6.append(" averageUIThreadTime=");
        sb6.append((this.f344661q.get() * 1.0f) / atomicLong.get());
        sb6.append("\naverageOtherTime=");
        AtomicLong atomicLong2 = this.f344659o;
        sb6.append((this.f344657m.get() * 1.0f) / atomicLong2.get());
        sb6.append(" averageOtherThreadTime=");
        sb6.append((this.f344658n.get() * 1.0f) / atomicLong2.get());
        sb6.append("\nuiTaskCount=");
        sb6.append(atomicLong.get());
        sb6.append(" otherTaskCount=");
        sb6.append(atomicLong2.get());
        sb6.append("\nuiBusyConcurrent=");
        sb6.append(this.f344663s[1]);
        sb6.append(" averageUIConcurrent=");
        sb6.append((r1[0] * 1.0f) / r1[1]);
        sb6.append(" concurrentRadio=");
        sb6.append((r1[1] * 1.0f) / atomicLong.get());
        m2.j("ThreadPool.Profiler", sb6.toString(), null);
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
    }
}
