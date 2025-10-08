package ng;

import com.tencent.magicbrush.MBRuntime;

/* loaded from: classes8.dex */
public final class a {
    public a(kotlin.jvm.internal.i iVar) {
    }

    public final c a(MBRuntime runtime, jg.g jsThreadHandler, b strategy) {
        c dVar;
        kotlin.jvm.internal.o.g(runtime, "runtime");
        kotlin.jvm.internal.o.g(jsThreadHandler, "jsThreadHandler");
        kotlin.jvm.internal.o.g(strategy, "strategy");
        int iOrdinal = strategy.ordinal();
        if (iOrdinal == 0) {
            dVar = new d(runtime, jsThreadHandler);
        } else if (iOrdinal == 1) {
            dVar = new g(runtime, jsThreadHandler);
        } else if (iOrdinal == 2) {
            dVar = new h(runtime, jsThreadHandler);
        } else if (iOrdinal == 3) {
            dVar = new k0(runtime, jsThreadHandler);
        } else {
            if (iOrdinal != 4) {
                throw new oh5.j();
            }
            dVar = new i0(runtime, jsThreadHandler);
        }
        hg.i.b("AnimationFrameHandler", "AnimationFrameHandler[" + dVar.b().name() + "] create " + Thread.currentThread().getName(), new Object[0]);
        dVar.d();
        return dVar;
    }
}
