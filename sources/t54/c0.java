package t54;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashMap;
import java.util.Map;
import r44.f0;
import rd5.t0;

/* loaded from: classes9.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    public static final c0 f361611a = new c0();

    /* renamed from: b, reason: collision with root package name */
    public static final Map f361612b;

    static {
        m2.j("cclover_test", "[init] call, start observe", null);
        f0 f0Var = f0.f341985a;
        f0Var.H().a(new l());
        f0Var.r(new m(), null);
        e54.x xVar = e54.x.f218689d;
        xVar.n().add(n.f361647d);
        xVar.p().add(o.f361648d);
        xVar.s().add(p.f361649d);
        f361612b = new LinkedHashMap();
    }

    public static /* synthetic */ void c(c0 c0Var, String str, String str2, boolean z16, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            str2 = "";
        }
        if ((i16 & 4) != 0) {
            z16 = false;
        }
        c0Var.b(str, str2, z16);
    }

    public final void a(Object listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        Map map = f361612b;
        synchronized (map) {
            if (((r) ((LinkedHashMap) map).get(Integer.valueOf(listener.hashCode()))) != null) {
                map.remove(Integer.valueOf(listener.hashCode()));
                m2.j("MicroMsg.TextStatus.TextStatusEventCenter", "forceCancelListener: " + listener, null);
            }
        }
    }

    public final void b(String str, String str2, boolean z16) {
        m2.j("MicroMsg.TextStatus.TextStatusEventCenter", "onNotify " + str + ", " + f361612b.size() + ", " + str2, null);
        ((t0) t0.f344539d).B(new b0(str, str2, z16));
    }
}
