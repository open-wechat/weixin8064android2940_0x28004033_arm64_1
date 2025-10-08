package t91;

import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.utils.s4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.y0;

/* loaded from: classes8.dex */
public final class z implements i, vb1.k {

    /* renamed from: a, reason: collision with root package name */
    public final k6 f362726a;

    /* renamed from: b, reason: collision with root package name */
    public final int f362727b;

    /* renamed from: c, reason: collision with root package name */
    public final String f362728c;

    /* renamed from: d, reason: collision with root package name */
    public final ICommLibReader f362729d;

    /* renamed from: e, reason: collision with root package name */
    public final String f362730e;

    /* renamed from: f, reason: collision with root package name */
    public String f362731f;

    /* renamed from: g, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f362732g;

    /* renamed from: h, reason: collision with root package name */
    public final AtomicBoolean f362733h;

    /* renamed from: i, reason: collision with root package name */
    public volatile x0 f362734i;

    /* renamed from: j, reason: collision with root package name */
    public di5.a f362735j;

    public z(k6 miniProgramRuntime, int i16, String str, ICommLibReader wxaCommLib) {
        kotlin.jvm.internal.o.g(miniProgramRuntime, "miniProgramRuntime");
        kotlin.jvm.internal.o.g(wxaCommLib, "wxaCommLib");
        this.f362726a = miniProgramRuntime;
        this.f362727b = i16;
        this.f362728c = str;
        this.f362729d = wxaCommLib;
        bv4.n0.c(f0.class);
        this.f362730e = "MicroMsg.MBFrameBizHostImpl(" + hashCode() + ')';
        this.f362732g = y0.b();
        this.f362733h = new AtomicBoolean(false);
    }

    public final x0 a() {
        String str;
        x0 x0Var = this.f362734i;
        if (x0Var != null) {
            return x0Var;
        }
        synchronized (this) {
            x0 x0Var2 = this.f362734i;
            if (x0Var2 != null) {
                return x0Var2;
            }
            x0 x0Var3 = new x0(this, this.f362728c, this.f362729d);
            x0Var3.F = new l(this);
            this.f362734i = x0Var3;
            x0 x0Var4 = this.f362734i;
            kotlin.jvm.internal.o.d(x0Var4);
            j23.e0 e0Var = x0Var4.f327887g;
            if (e0Var == null || (str = ((p23.r0) e0Var).f323881b) == null) {
                str = "";
            }
            this.f362731f = str;
            m2.j(this.f362730e, "bind bizInstance:" + c() + ", with runtime:" + this.f362726a + ", biz:" + this.f362727b + ", fsPath:" + this.f362728c, null);
            x0 x0Var5 = this.f362734i;
            kotlin.jvm.internal.o.d(x0Var5);
            return x0Var5;
        }
    }

    public final Object b(Continuation continuation) {
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        if (this.f362733h.get()) {
            Result.Companion companion = Result.INSTANCE;
            rVar.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
        } else {
            o oVar = new o(this, rVar);
            if (s4.a()) {
                oVar.invoke();
            } else {
                s4.b(new m(this, rVar, oVar));
            }
        }
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }

    public final String c() {
        String str = this.f362731f;
        if (str != null) {
            return str;
        }
        kotlin.jvm.internal.o.o("bizInstanceName");
        throw null;
    }

    public vb1.y d(String appId) {
        Object obj = null;
        if (appId == null || appId.length() == 0) {
            return null;
        }
        com.tencent.mm.plugin.appbrand.launch.magicbrush_frame.k0 k0Var = com.tencent.mm.plugin.appbrand.launch.magicbrush_frame.k0.f79429a;
        String strC = c();
        kotlin.jvm.internal.o.g(appId, "appId");
        Iterator it = com.tencent.mm.plugin.appbrand.launch.magicbrush_frame.k0.f79430b.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            vb1.y yVar = (vb1.y) next;
            if (kotlin.jvm.internal.o.b(yVar.f380783c.f79381i, strC) && kotlin.jvm.internal.o.b(yVar.c(), appId)) {
                obj = next;
                break;
            }
        }
        return (vb1.y) obj;
    }

    public final void e(di5.a aVar) {
        if (this.f362733h.get()) {
            return;
        }
        if (s4.a()) {
            aVar.invoke();
        } else {
            x3.h(new y(this, aVar));
        }
    }
}
