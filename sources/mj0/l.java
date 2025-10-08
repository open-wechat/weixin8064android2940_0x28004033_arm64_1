package mj0;

import ah0.v;
import com.tencent.mm.sdk.platformtools.f4;
import com.tencent.mm.sdk.platformtools.w1;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;

/* loaded from: classes15.dex */
public final class l {

    /* renamed from: b, reason: collision with root package name */
    public static final h f305588b = new h(null);

    /* renamed from: c, reason: collision with root package name */
    public static final oh5.g f305589c = oh5.h.a(g.f305579d);

    /* renamed from: d, reason: collision with root package name */
    public static final String f305590d = "MicroMsg.Loader.TargetCenter";

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f305591a = new ConcurrentHashMap();

    public l(kotlin.jvm.internal.i iVar) {
    }

    public final void a(sj0.a data, rj0.e result, w1 w1Var) {
        o.g(data, "data");
        o.g(result, "result");
        final j jVar = new j(this, data, result, w1Var);
        if (w1Var == null) {
            v.V(jVar);
        } else {
            ((f4) w1Var).a(new Runnable(jVar) { // from class: mj0.k

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ di5.a f305587d;

                {
                    o.g(jVar, "function");
                    this.f305587d = jVar;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f305587d.invoke();
                }
            });
        }
    }

    public final void b(f target, sj0.a data, String reason) {
        o.g(target, "target");
        o.g(data, "data");
        o.g(reason, "reason");
        ConcurrentHashMap concurrentHashMap = this.f305591a;
        oh5.l lVar = (oh5.l) concurrentHashMap.get(Integer.valueOf(target.c()));
        if (lVar == null || !o.b(lVar.f319907d, data)) {
            return;
        }
        concurrentHashMap.remove(Integer.valueOf(target.c()));
    }
}
