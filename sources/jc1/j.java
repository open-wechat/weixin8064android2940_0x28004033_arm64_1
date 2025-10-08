package jc1;

import android.content.Context;
import android.os.Trace;
import c4.t;
import c4.v;
import com.luggage.trace.ProfileInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.o;
import wk5.p0;

/* loaded from: classes8.dex */
public final class j implements b {

    /* renamed from: a */
    public static final j f279088a = new j();

    static {
        Object objM311constructorimpl;
        Context context = a3.f181960a;
        if (!f.f279082a.compareAndSet(false, true)) {
            m2.j("MicroMsg.LuggageSystrace", "enable, hasTryEnable", null);
            return;
        }
        if ((context == null || (context.getApplicationInfo().flags & 2) == 0) ? false : true) {
            m2.j("MicroMsg.LuggageSystrace", "enable, isDebuggable", null);
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(Trace.class.getDeclaredMethod("setAppTracingAllowed", Boolean.TYPE).invoke(null, Boolean.TRUE));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl == null) {
            return;
        }
        m2.n("MicroMsg.LuggageSystrace", thM314exceptionOrNullimpl, "enable, reflect setAppTracingAllowed failure", new Object[0]);
    }

    @Override // fb.b
    public void a(long j16, long j17, double d16) {
    }

    @Override // fb.b
    public void b(String data, double d16) {
        o.g(data, "data");
    }

    @Override // fb.b
    public void c(String category, String name) {
        o.g(category, "category");
        o.g(name, "name");
        AtomicBoolean atomicBoolean = f.f279082a;
        String strY0 = p0.y0(name, 127);
        Method method = v.f19481b;
        t.a(strY0);
    }

    @Override // fb.b
    public void d(long j16, long j17) {
    }

    @Override // fb.b
    public void e(String filePath) {
        o.g(filePath, "filePath");
    }

    @Override // fb.b
    public void f(String category, String name, double d16, double d17) {
        o.g(category, "category");
        o.g(name, "name");
    }

    @Override // jc1.b
    public void flush() {
    }

    @Override // fb.b
    public void g() {
        AtomicBoolean atomicBoolean = f.f279082a;
        Method method = v.f19481b;
        t.b();
    }

    @Override // fb.b
    public ProfileInfo h() {
        return null;
    }

    @Override // fb.b
    public void i() {
    }

    @Override // fb.b
    public void init() {
    }

    @Override // fb.b
    /* renamed from: isTracing */
    public boolean getF27432a() {
        return false;
    }

    @Override // fb.b
    public void j(int i16) {
    }

    @Override // fb.b
    public int k(String category, String name) {
        o.g(category, "category");
        o.g(name, "name");
        return -1;
    }

    @Override // fb.b
    public void release() {
    }
}
