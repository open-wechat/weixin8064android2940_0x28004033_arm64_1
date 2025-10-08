package n11;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.y0;

/* loaded from: classes8.dex */
public final class d0 implements com.tencent.mm.plugin.appbrand.utils.a, de5.h {

    /* renamed from: d */
    public final q11.c f308162d;

    /* renamed from: e */
    public final String f308163e;

    /* renamed from: f */
    public di5.a f308164f;

    public d0(q11.c cmd) {
        kotlin.jvm.internal.o.g(cmd, "cmd");
        this.f308162d = cmd;
        this.f308163e = "MicroMsg.AppBrand.GetCodeRetryQueueNewImpl.RunCmdTask";
    }

    public final di5.a a() {
        di5.a aVar = this.f308164f;
        if (aVar != null) {
            return aVar;
        }
        kotlin.jvm.internal.o.o("notifyQueueCallback");
        throw null;
    }

    public final Object b(Continuation continuation) {
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        new m11.i(this.f308162d, new c0(rVar)).c();
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return this.f308163e;
    }

    @Override // java.lang.Runnable
    public void run() {
        StringBuilder sb6 = new StringBuilder("try record ");
        q11.c cVar = this.f308162d;
        sb6.append(cVar);
        m2.j(this.f308163e, sb6.toString(), null);
        e0.f308166h.add(cVar.field_appId);
        kotlinx.coroutines.l.d(y0.b(), p1.f293216c, null, new b0(this, cVar, null), 2, null);
    }
}
