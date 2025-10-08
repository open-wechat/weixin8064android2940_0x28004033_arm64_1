package fk;

import com.eclipsesource.mmv8.IV8Tracer;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public final class n3 implements IV8Tracer {
    @Override // com.eclipsesource.mmv8.IV8Tracer
    public void beginSection(String scetionName) {
        kotlin.jvm.internal.o.g(scetionName, "scetionName");
        int i16 = jc1.d.f279080a;
        int i17 = jc1.e.f279081a;
        AtomicBoolean atomicBoolean = jc1.f.f279082a;
        String strY0 = wk5.p0.y0(scetionName, 127);
        Method method = c4.v.f19481b;
        c4.t.a(strY0);
    }

    @Override // com.eclipsesource.mmv8.IV8Tracer
    public void endSection() {
        int i16 = jc1.d.f279080a;
        int i17 = jc1.e.f279081a;
        AtomicBoolean atomicBoolean = jc1.f.f279082a;
        Method method = c4.v.f19481b;
        c4.t.b();
    }
}
