package cj2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.concurrent.atomic.AtomicReference;
import nt0.kc;

/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a */
    public final String f24039a;

    /* renamed from: b */
    public final q3 f24040b;

    /* renamed from: c */
    public final AtomicReference f24041c;

    public c(String name) {
        kotlin.jvm.internal.o.g(name, "name");
        this.f24039a = "Finder.ExpiredTimer#".concat(name);
        q3 q3Var = new q3(name);
        q3Var.setLogging(false);
        this.f24040b = q3Var;
        this.f24041c = new AtomicReference();
    }

    public static /* synthetic */ void b(c cVar, b bVar, long j16, String str, a aVar, int i16, Object obj) {
        if ((i16 & 8) != 0) {
            aVar = a.f24027d;
        }
        cVar.a(bVar, j16, str, aVar);
    }

    public final void a(b runnable, long j16, String tag, a triggerSource) {
        kotlin.jvm.internal.o.g(runnable, "runnable");
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(triggerSource, "triggerSource");
        long jMax = Math.max(0L, j16);
        q3 q3Var = this.f24040b;
        q3Var.removeCallbacksAndMessages(null);
        runnable.f24031d = jMax;
        runnable.f24032e = kc.c();
        runnable.f24033f = triggerSource;
        q3Var.postDelayed(runnable, jMax);
        m2.j(this.f24039a, "[postDelayed] delay=" + runnable.f24031d + "ms triggerSource=" + triggerSource + ", hash=" + runnable.hashCode() + " tag=" + tag, null);
    }

    public final b c(String tag) {
        kotlin.jvm.internal.o.g(tag, "tag");
        this.f24041c.set(null);
        this.f24040b.removeCallbacksAndMessages(null);
        m2.j(this.f24039a, "[stop] tag=" + tag + ", null", null);
        return null;
    }
}
