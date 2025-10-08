package ca4;

import com.tencent.mm.sdk.platformtools.r4;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public class f0 extends de5.n {

    /* renamed from: d, reason: collision with root package name */
    public long f21372d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f21373e;

    /* renamed from: f, reason: collision with root package name */
    public long f21374f;

    /* renamed from: g, reason: collision with root package name */
    public long f21375g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ g0 f21376h;

    public f0(g0 g0Var) {
        long jCurrentTimeMillis;
        long j16;
        this.f21376h = g0Var;
        long jLongValue = 0;
        if (v.f21443e) {
            jCurrentTimeMillis = v.f21440b + (System.currentTimeMillis() - v.f21442d);
        } else {
            jCurrentTimeMillis = v.f21440b;
        }
        this.f21373e = jCurrentTimeMillis;
        if (v.f21443e) {
            long jCurrentTimeMillis2 = System.currentTimeMillis() - v.f21442d;
            long j17 = v.f21441c;
            if (jCurrentTimeMillis2 > 0) {
                Map map = n0.f21415a;
                if (((HashMap) map).containsKey(v.f21444f)) {
                    kotlin.jvm.internal.o.d(((HashMap) map).get(v.f21444f));
                    jLongValue = (long) (((Number) r9).longValue() * ((jCurrentTimeMillis2 / 1000) / 60));
                }
            }
            j16 = j17 + jLongValue;
        } else {
            j16 = v.f21441c;
        }
        this.f21374f = j16;
        Map map2 = q.f21428a;
        this.f21375g = r4.G().o("FileTransportStats_accumulateSize");
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x026f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02ed A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0938  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0941  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0961  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            Method dump skipped, instructions count: 2683
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ca4.f0.run():void");
    }
}
