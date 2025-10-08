package b43;

import com.tencent.mm.plugin.appbrand.appstorage.i1;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public final class g0 {

    /* renamed from: d, reason: collision with root package name */
    public static boolean f11877d;

    /* renamed from: e, reason: collision with root package name */
    public static boolean f11878e;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ ki5.v[] f11875b = {kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(g0.class, "disableShowAlert", "getDisableShowAlert()Z", 0))};

    /* renamed from: a, reason: collision with root package name */
    public static final g0 f11874a = new g0();

    /* renamed from: c, reason: collision with root package name */
    public static final ue.s f11876c = new ue.s(Boolean.FALSE);

    public final void a() {
        m2.j("MBServerUtil", "start load so", null);
        c0 c0Var = new c0();
        hg.d.f261298b = c0Var;
        w7.c.f389485a = new hg.b(c0Var);
        hg.d.a();
        hg.d.b("wxa-runtime-binding");
        hg.d.b("gamelog_delegate");
        m2.j("MBServerUtil", "load so done", null);
    }

    public final void b(String serialTag, di5.a theThing) {
        kotlin.jvm.internal.o.g(serialTag, "serialTag");
        kotlin.jvm.internal.o.g(theThing, "theThing");
        ((rd5.t0) rd5.t0.f344539d).b(new d0(theThing), serialTag);
    }

    public final ByteBuffer c(j23.t pkgManagement, String path) {
        kotlin.jvm.internal.o.g(pkgManagement, "pkgManagement");
        kotlin.jvm.internal.o.g(path, "path");
        zc1.e0 e0Var = new zc1.e0();
        i1 file = pkgManagement.b().readFile(path, e0Var);
        kotlin.jvm.internal.o.f(file, "readFile(...)");
        if (file == i1.OK) {
            return (ByteBuffer) e0Var.f443487a;
        }
        return null;
    }
}
