package nx;

import com.tencent.mm.sdk.platformtools.a3;
import rg0.j1;

/* loaded from: classes7.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f314925a = new d();

    /* renamed from: b, reason: collision with root package name */
    public static boolean f314926b;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f314927c;

    static {
        com.tencent.wechat.aff.ecs.d.f202696a = c.f314924a;
        if (a3.q() && j1.h() && j1.a()) {
            ((rd5.t0) rd5.t0.f344539d).a(b.f314918d);
        }
    }

    public final synchronized void a() {
        if (!f314926b && !f314927c) {
            f314926b = true;
            com.tencent.wechat.aff.ecs.c cVar = com.tencent.wechat.aff.ecs.c.f202694b;
            kotlin.jvm.internal.o.f(cVar, "getInstance(...)");
            cVar.b();
            f314927c = true;
        }
    }
}
