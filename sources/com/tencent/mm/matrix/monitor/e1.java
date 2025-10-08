package com.tencent.mm.matrix.monitor;

import com.tencent.matrix.lifecycle.owners.ProcessDeepBackgroundOwner;
import com.tencent.matrix.lifecycle.owners.ProcessStagedBackgroundOwner;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public final class e1 {

    /* renamed from: a */
    public static final e1 f64740a = new e1();

    /* renamed from: b */
    public static final long f64741b;

    /* renamed from: c */
    public static final long f64742c;

    /* renamed from: d */
    public static final long f64743d;

    static {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        f64741b = timeUnit.toMillis(1L);
        f64742c = timeUnit.toMillis(3L);
        f64743d = timeUnit.toMillis(5L);
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(com.tencent.mm.matrix.monitor.e1 r54, com.tencent.matrix.util.MemInfo r55, int r56, long r57) {
        /*
            Method dump skipped, instructions count: 874
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.matrix.monitor.e1.a(com.tencent.mm.matrix.monitor.e1, com.tencent.matrix.util.MemInfo, int, long):void");
    }

    public final qh.p b() {
        long j16 = 600 * 1024;
        return new qh.p(true, ProcessDeepBackgroundOwner.INSTANCE, f64742c, d(150), d(250), j16, j16, 3, t0.f64796d);
    }

    public final qh.p c() {
        long j16 = 800 * 1024;
        return new qh.p(true, ProcessStagedBackgroundOwner.INSTANCE, f64742c, d(250), d(500), j16, j16, 3, a1.f64720d);
    }

    public final long d(int i16) {
        return i16 * 1024 * 1024;
    }
}
