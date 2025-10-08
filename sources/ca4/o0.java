package ca4;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.wcdb.core.Database;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public class o0 {

    /* renamed from: d */
    public static o0 f21418d;

    /* renamed from: e */
    public static boolean f21419e;

    /* renamed from: a */
    public final Map f21420a = new ConcurrentHashMap();

    /* renamed from: b */
    public long f21421b = Long.MIN_VALUE;

    /* renamed from: c */
    public long f21422c = Database.DictDefaultMatchValue;

    public o0() {
        a(0, 1, 60000L, false);
        if (a3.q()) {
            a(0, 2, 900000L, true);
            a(0, 3, 1800000L, true);
        }
    }

    public static o0 b() {
        if (f21418d == null) {
            synchronized (o0.class) {
                if (f21418d == null) {
                    f21418d = new o0();
                }
            }
        }
        return f21418d;
    }

    /* JADX WARN: Removed duplicated region for block: B:162:0x017c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean c() {
        /*
            Method dump skipped, instructions count: 472
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ca4.o0.c():boolean");
    }

    public void a(int i16, int i17, long j16, boolean z16) {
        g0 g0Var = new g0(new h0());
        g0Var.f21351b = j16;
        g0Var.f21352c = i16;
        g0Var.f21353d = z16;
        g0Var.f21356g = new o0$$a(this, i17);
        this.f21420a.put(Integer.valueOf(i17), g0Var);
        long j17 = this.f21421b;
        long j18 = g0Var.f21351b;
        if (j17 < j18) {
            this.f21421b = j18;
        }
        if (this.f21422c > j18) {
            this.f21422c = j18;
        }
    }
}
