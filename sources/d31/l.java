package d31;

import java.util.HashMap;
import wk5.n0;

/* loaded from: classes8.dex */
public final class l extends v {

    /* renamed from: f, reason: collision with root package name */
    public static final HashMap f207724f;

    /* renamed from: c, reason: collision with root package name */
    public final String f207725c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f207726d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f207727e;

    static {
        k kVar = new k(null);
        f207724f = new HashMap();
        k.a(kVar, new l("localso", false, false, 4, null));
        k.a(kVar, new l("renderprofiler", false, false, 4, null));
        k.a(kVar, new l("debugNode", false, false, 4, null));
        k.a(kVar, new l("tracejstask", false, false, 4, null));
    }

    public l(String kv5, boolean z16, boolean z17, int i16, kotlin.jvm.internal.i iVar) {
        z17 = (i16 & 4) != 0 ? true : z17;
        kotlin.jvm.internal.o.g(kv5, "kv");
        this.f207725c = kv5;
        this.f207726d = z16;
        this.f207727e = z17;
        n0.K(kv5);
    }

    public static final l i(String kv_name) {
        kotlin.jvm.internal.o.g(kv_name, "kv_name");
        Object obj = f207724f.get(kv_name);
        kotlin.jvm.internal.o.d(obj);
        return (l) obj;
    }

    @Override // d31.v
    public boolean c() {
        return this.f207727e;
    }

    @Override // d31.v
    public String d() {
        return this.f207725c;
    }

    @Override // d31.v
    public Object f() {
        return Boolean.valueOf(this.f207726d);
    }

    @Override // d31.v
    public Object g(String str) {
        return h(str);
    }
}
