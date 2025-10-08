package fk;

import android.os.SystemClock;
import com.eclipsesource.mmv8.V8;
import com.eclipsesource.mmv8.V8TracerAccessible;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public abstract class o3 {

    /* renamed from: a, reason: collision with root package name */
    public static final long f230060a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f230061b = 0;

    static {
        V8TracerAccessible.setTracer(new n3());
        try {
            int i16 = jc1.d.f279080a;
            int i17 = jc1.e.f279081a;
            AtomicBoolean atomicBoolean = jc1.f.f279082a;
            String strY0 = wk5.p0.y0("LoadV8So", 127);
            Method method = c4.v.f19481b;
            c4.t.a(strY0);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            V8.getFlags();
            e0.class.getClassLoader();
            eo.d0.n("mmv8");
            e0.class.getClassLoader();
            eo.d0.n("mmnode");
            e0.class.getClassLoader();
            eo.d0.n("mmj2v8");
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            f230060a = jElapsedRealtime2;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.V8Env", "init, cost " + jElapsedRealtime2 + " ms", null);
            c4.t.b();
        } catch (Throwable th6) {
            int i18 = jc1.d.f279080a;
            int i19 = jc1.e.f279081a;
            AtomicBoolean atomicBoolean2 = jc1.f.f279082a;
            Method method2 = c4.v.f19481b;
            c4.t.b();
            throw th6;
        }
    }
}
