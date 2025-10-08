package k6;

import android.app.ActivityManager;
import android.content.Context;
import kotlin.jvm.internal.o;
import l6.e;
import ph5.p0;
import pl5.i0;
import pl5.m;
import pl5.n;
import pl5.w0;
import t6.a0;
import t6.d0;
import t6.s;
import t6.v;
import t6.y;

/* loaded from: classes12.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final Context f286541a;

    /* renamed from: b, reason: collision with root package name */
    public v6.c f286542b;

    /* renamed from: c, reason: collision with root package name */
    public c f286543c;

    /* renamed from: d, reason: collision with root package name */
    public final z6.j f286544d;

    /* renamed from: e, reason: collision with root package name */
    public final double f286545e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f286546f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f286547g;

    public i(Context context) {
        Object objB;
        kotlin.jvm.internal.o.g(context, "context");
        Context applicationContext = context.getApplicationContext();
        kotlin.jvm.internal.o.f(applicationContext, "context.applicationContext");
        this.f286541a = applicationContext;
        this.f286542b = v6.c.f379123m;
        this.f286543c = null;
        this.f286544d = new z6.j(false, false, false, 7, null);
        try {
            Object obj = u3.j.f369215a;
            objB = u3.f.b(applicationContext, ActivityManager.class);
        } catch (Exception unused) {
        }
        if (objB == null) {
            throw new IllegalStateException(("System service of type " + ActivityManager.class + " was not found.").toString());
        }
        double d16 = ((ActivityManager) objB).isLowRamDevice() ? 0.15d : 0.2d;
        this.f286545e = d16;
        this.f286546f = true;
        this.f286547g = true;
    }

    public final j a() {
        int largeMemoryClass;
        Object objB;
        Context context = this.f286541a;
        kotlin.jvm.internal.o.g(context, "context");
        try {
            Object obj = u3.j.f369215a;
            objB = u3.f.b(context, ActivityManager.class);
        } catch (Exception unused) {
            largeMemoryClass = 256;
        }
        if (objB == null) {
            throw new IllegalStateException(("System service of type " + ActivityManager.class + " was not found.").toString());
        }
        ActivityManager activityManager = (ActivityManager) objB;
        largeMemoryClass = (context.getApplicationInfo().flags & 1048576) != 0 ? activityManager.getLargeMemoryClass() : activityManager.getMemoryClass();
        double d16 = this.f286545e * largeMemoryClass;
        double d17 = 1024;
        long j16 = (long) (d16 * d17 * d17);
        int i16 = (int) (j16 * 0.0d);
        int i17 = (int) (j16 - i16);
        l6.a dVar = i16 == 0 ? new l6.d() : new l6.f(i16, null, null, null, 6, null);
        d0 yVar = this.f286547g ? new y(null) : t6.d.f361685a;
        l6.c gVar = this.f286546f ? new l6.g(yVar, dVar, null) : e.f296101a;
        int i18 = a0.f361677a;
        s sVar = new s(i17 > 0 ? new v(yVar, gVar, i17, null) : yVar instanceof y ? new t6.e(yVar) : t6.b.f361678b, yVar, gVar, dVar);
        Context context2 = this.f286541a;
        v6.c cVar = this.f286542b;
        l6.a aVar = sVar.f361729d;
        h hVar = new h(this);
        i0 i0Var = z6.d.f442014a;
        final oh5.g gVarA = oh5.h.a(hVar);
        pl5.m mVar = new pl5.m() { // from class: z6.d$$a
            @Override // pl5.m
            public final n a(w0 w0Var) {
                oh5.g lazy = gVarA;
                o.g(lazy, "$lazy");
                return ((m) lazy.getValue()).a(w0Var);
            }
        };
        f fVar = f.f286538a;
        c cVar2 = this.f286543c;
        if (cVar2 == null) {
            p0 p0Var = p0.f327427d;
            cVar2 = new c(p0Var, p0Var, p0Var, p0Var);
        }
        return new p(context2, cVar, aVar, sVar, mVar, fVar, cVar2, this.f286544d, null);
    }
}
