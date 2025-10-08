package com.tencent.mm.plugin.finder.feed.model.internal;

import kotlinx.coroutines.p1;

/* loaded from: classes2.dex */
public abstract class x extends p0 {
    private c65.c lifeCycleKeeper = new c65.c();
    private final kotlinx.coroutines.x0 workerScope = kotlinx.coroutines.y0.a(p1.f293216c);
    private final kotlinx.coroutines.x0 mainScope = kotlinx.coroutines.y0.a(kotlinx.coroutines.internal.b0.f293133a);

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void alive() {
        super.alive();
        this.lifeCycleKeeper = new c65.c();
    }

    public IResponse callInit() {
        return new b0();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void dead() {
        super.dead();
        this.lifeCycleKeeper.dead();
        kotlinx.coroutines.y0.e(this.workerScope, null, 1, null);
        kotlinx.coroutines.y0.e(this.mainScope, null, 1, null);
    }

    public abstract IResponse dealOnSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.i iVar, com.tencent.mm.protobuf.f fVar);

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetch(Object obj, n0 callback, boolean z16) {
        kotlin.jvm.internal.o.g(callback, "callback");
        if (obj == null || !(obj instanceof com.tencent.mm.modelbase.i)) {
            return;
        }
        ma5.g gVarM = ((com.tencent.mm.modelbase.i) obj).j().m(this.lifeCycleKeeper);
        final v vVar = new v(this, obj, callback);
        gVarM.K(new a65.a(vVar) { // from class: com.tencent.mm.plugin.finder.feed.model.internal.w

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ di5.l f102195a;

            {
                kotlin.jvm.internal.o.g(vVar, "function");
                this.f102195a = vVar;
            }

            @Override // a65.a
            public final /* synthetic */ Object call(Object obj2) {
                return this.f102195a.invoke(obj2);
            }
        });
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchInit(n0 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        if (genInitCgi() != null) {
            p0.fetch$default(this, genInitCgi(), callback, false, 4, null);
            return;
        }
        IResponse iResponseCallInit = callInit();
        iResponseCallInit.setPullType(1000);
        callback.onFetchDone(iResponseCallInit);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchLoadMore(n0 callback, boolean z16) {
        kotlin.jvm.internal.o.g(callback, "callback");
        p0.fetch$default(this, genLoadMoreCgi(), callback, false, 4, null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchPreload(n0 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        p0.fetch$default(this, genRefreshCgi(), callback, false, 4, null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchRefresh(n0 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        p0.fetch$default(this, genRefreshCgi(), callback, false, 4, null);
    }

    public com.tencent.mm.modelbase.i genInitCgi() {
        return null;
    }

    public abstract com.tencent.mm.modelbase.i genLoadMoreCgi();

    public abstract com.tencent.mm.modelbase.i genRefreshCgi();

    public final c65.c getLifeCycleKeeper() {
        return this.lifeCycleKeeper;
    }

    public final kotlinx.coroutines.x0 getMainScope() {
        return this.mainScope;
    }

    public final kotlinx.coroutines.x0 getWorkerScope() {
        return this.workerScope;
    }

    public final void setLifeCycleKeeper(c65.c cVar) {
        kotlin.jvm.internal.o.g(cVar, "<set-?>");
        this.lifeCycleKeeper = cVar;
    }
}
