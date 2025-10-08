package com.tencent.mm.plugin.sns.model;

import android.os.SystemClock;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import wq4.q84;

/* loaded from: classes4.dex */
public class u1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f154937d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f154938e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.w6 f154939f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f154940g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ i1 f154941h;

    public u1(i1 i1Var, List list, int i16, com.tencent.mm.storage.w6 w6Var, String str) {
        this.f154941h = i1Var;
        this.f154937d = list;
        this.f154938e = i16;
        this.f154939f = w6Var;
        this.f154940g = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$5");
        boolean z17 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LazyerImageLoader2", "pushToImageLoaderUi %d", Integer.valueOf(this.f154937d.size()));
        pw3.q0 q0Var = new pw3.q0(this.f154937d);
        q0Var.e(pw3.x0.Q(this.f154937d));
        q0Var.d(this.f154938e);
        boolean z18 = true;
        for (int i16 = 0; i16 < this.f154937d.size() && i16 < 9; i16++) {
            q84 q84Var = (q84) this.f154937d.get(i16);
            m0 m0VarZb = l4.Zb();
            String str = q84Var.f408099d;
            m0VarZb.getClass();
            SnsMethodCalculate.markStartTimeMs("checkMediaIdDownloading", "com.tencent.mm.plugin.sns.model.DownloadManager");
            synchronized (m0VarZb.f154686g) {
                try {
                    if (((ConcurrentHashMap) m0VarZb.f154693n).containsKey(pw3.x0.I(1, str))) {
                        SnsMethodCalculate.markEndTimeMs("checkMediaIdDownloading", "com.tencent.mm.plugin.sns.model.DownloadManager");
                    } else if (((ConcurrentHashMap) m0VarZb.f154693n).containsKey(pw3.x0.I(5, str))) {
                        SnsMethodCalculate.markEndTimeMs("checkMediaIdDownloading", "com.tencent.mm.plugin.sns.model.DownloadManager");
                    } else {
                        SnsMethodCalculate.markEndTimeMs("checkMediaIdDownloading", "com.tencent.mm.plugin.sns.model.DownloadManager");
                        z16 = false;
                    }
                    z16 = true;
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("checkMediaIdDownloading", "com.tencent.mm.plugin.sns.model.DownloadManager");
                    throw th6;
                }
            }
            if (z16) {
                z18 = false;
            } else {
                if (!com.tencent.mm.vfs.w6.k(f6.d(l4.ga(), q84Var.f408099d) + pw3.x0.W(q84Var))) {
                    if (!com.tencent.mm.vfs.w6.k(f6.d(l4.ga(), q84Var.f408099d) + pw3.x0.L(q84Var))) {
                        if (!com.tencent.mm.vfs.w6.k(f6.d(l4.ga(), q84Var.f408099d) + pw3.x0.f0(q84Var))) {
                            if (!com.tencent.mm.vfs.w6.k(f6.d(l4.ga(), q84Var.f408099d) + pw3.x0.Y(q84Var))) {
                                l4.Zb().e(q84Var, q84Var.f408100e == 6 ? 5 : 1, q0Var, this.f154939f, this.f154940g);
                                z18 = false;
                            }
                        }
                    }
                }
            }
        }
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        if (jElapsedRealtime2 > 100) {
            StringBuilder sb6 = new StringBuilder("fileexist check2  endtime ");
            sb6.append(jElapsedRealtime2);
            sb6.append(" ");
            sb6.append(Thread.currentThread().getName());
            sb6.append(" ");
            sb6.append(vj0.b.f0());
            sb6.append("  ");
            l4.Ma();
            sb6.append(q0Var.c());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LazyerImageLoader2", sb6.toString(), null);
        }
        i1 i1Var = this.f154941h;
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        long j16 = i1Var.f154483a;
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        if (SystemClock.elapsedRealtime() - j16 > 60000) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Long lValueOf = Long.valueOf(jElapsedRealtime2);
            String name = Thread.currentThread().getName();
            l4.Ma();
            g0Var.c(11696, 1, lValueOf, 0, name, "", vj0.b.f0());
            i1 i1Var2 = this.f154941h;
            long jElapsedRealtime3 = SystemClock.elapsedRealtime();
            SnsMethodCalculate.markStartTimeMs("access$402", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            i1Var2.f154483a = jElapsedRealtime3;
            SnsMethodCalculate.markEndTimeMs("access$402", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        }
        String strQ = pw3.x0.Q(this.f154937d);
        if (z18) {
            l4.sd().post(new t1(this, strQ));
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$5");
    }
}
