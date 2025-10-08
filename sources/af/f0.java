package af;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public final class f0 implements n {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f2793a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2794b;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicInteger f2795c;

    public f0(boolean z16, String namePrefix) {
        kotlin.jvm.internal.o.g(namePrefix, "namePrefix");
        this.f2793a = z16;
        this.f2794b = namePrefix;
        this.f2795c = new AtomicInteger(0);
        m2.j("MicroMsg.SameLayerPluginHandlerThreadProvider", "<init>, usePooledImpl: " + z16, null);
    }

    public static final n b(g0 type) {
        kotlin.jvm.internal.o.g(type, "type");
        return new f0(type != g0.f2796d, type.name() + "Thread_");
    }

    public o a() {
        String str = this.f2794b + this.f2795c.getAndIncrement();
        m2.j("MicroMsg.SameLayerPluginHandlerThreadProvider", "create, name: " + str, null);
        return this.f2793a ? new b0(str) : new e0(str);
    }
}
