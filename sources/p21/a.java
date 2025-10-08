package p21;

import com.tencent.mm.plugin.appbrand.debugger.console.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import kotlin.jvm.internal.o;
import vs4.c;

/* loaded from: classes8.dex */
public final class a {

    /* renamed from: a */
    public static final a f323746a = new a();

    /* renamed from: b */
    public static final boolean f323747b;

    static {
        String str = z.f182616a;
        f323747b = c.a();
    }

    public final void a(String tag, String msg) {
        o.g(tag, "tag");
        o.g(msg, "msg");
        m2.j(tag, msg, null);
        if (f323747b) {
            n0.f73265a.b().logI(0L, null, null, null, 0, 0, 0L, 0L, tag + ": " + msg);
        }
    }

    public final void b(String tag, String msg) {
        o.g(tag, "tag");
        o.g(msg, "msg");
        m2.s(tag, msg, null);
        if (f323747b) {
            n0.f73265a.b().logW(0L, null, null, null, 0, 0, 0L, 0L, tag + ": " + msg);
        }
    }
}
