package d24;

import com.tencent.mm.plugin.report.service.g0;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a */
    public static final b f207609a = new b();

    /* renamed from: b */
    public static long f207610b;

    /* renamed from: c */
    public static final Map f207611c;

    /* renamed from: d */
    public static long f207612d;

    /* renamed from: e */
    public static int f207613e;

    /* renamed from: f */
    public static int f207614f;

    /* renamed from: g */
    public static boolean f207615g;

    static {
        Map mapSynchronizedMap = Collections.synchronizedMap(new HashMap());
        o.f(mapSynchronizedMap, "synchronizedMap(...)");
        f207611c = mapSynchronizedMap;
    }

    public final boolean a() {
        return f207612d > 0;
    }

    public final void b(long j16, long j17, long j18) {
        if (j16 < 0) {
            return;
        }
        g0.INSTANCE.B(j16, j17, j18);
    }
}
