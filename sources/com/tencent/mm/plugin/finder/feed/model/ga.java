package com.tencent.mm.plugin.finder.feed.model;

import java.lang.ref.WeakReference;
import wq4.kw5;

/* loaded from: classes2.dex */
public final class ga extends com.tencent.mm.plugin.finder.feed.model.internal.p0 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public boolean f102035d;

    /* renamed from: e */
    public WeakReference f102036e = new WeakReference(null);

    /* renamed from: f */
    public com.tencent.mm.plugin.finder.feed.model.internal.n0 f102037f;

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void alive() {
        super.alive();
        rg0.j1.d().a(5225, this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void dead() {
        super.dead();
        rg0.j1.d().s(5225, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0018  */
    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void fetchInit(com.tencent.mm.plugin.finder.feed.model.internal.n0 r7) {
        /*
            r6 = this;
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.o.g(r7, r0)
            java.lang.ref.WeakReference r0 = r6.f102036e
            java.lang.Object r0 = r0.get()
            com.tencent.mm.plugin.finder.feed.model.FinderPoiFeedLoader r0 = (com.tencent.mm.plugin.finder.feed.model.FinderPoiFeedLoader) r0
            r1 = 0
            if (r0 == 0) goto L18
            boolean r0 = r0.c()
            r2 = 1
            if (r0 != r2) goto L18
            goto L19
        L18:
            r2 = r1
        L19:
            r0 = 1000(0x3e8, float:1.401E-42)
            if (r2 == 0) goto L4e
            java.lang.ref.WeakReference r2 = r6.f102036e
            java.lang.Object r2 = r2.get()
            com.tencent.mm.plugin.finder.feed.model.FinderPoiFeedLoader r2 = (com.tencent.mm.plugin.finder.feed.model.FinderPoiFeedLoader) r2
            r3 = 0
            if (r2 == 0) goto L2d
            com.tencent.mm.protobuf.g r2 = r2.getLastBuffer()
            goto L2e
        L2d:
            r2 = r3
        L2e:
            com.tencent.mm.plugin.finder.feed.model.internal.IResponse r4 = new com.tencent.mm.plugin.finder.feed.model.internal.IResponse
            java.lang.String r5 = ""
            r4.<init>(r1, r1, r5)
            r4.setLastBuffer(r2)
            java.lang.ref.WeakReference r1 = r6.f102036e
            java.lang.Object r1 = r1.get()
            com.tencent.mm.plugin.finder.feed.model.FinderPoiFeedLoader r1 = (com.tencent.mm.plugin.finder.feed.model.FinderPoiFeedLoader) r1
            if (r1 == 0) goto L44
            java.util.List r3 = r1.f101679n
        L44:
            r4.setIncrementList(r3)
            r4.setPullType(r0)
            r7.onFetchDone(r4)
            goto L59
        L4e:
            com.tencent.mm.plugin.finder.feed.model.internal.b0 r1 = new com.tencent.mm.plugin.finder.feed.model.internal.b0
            r1.<init>()
            r1.setPullType(r0)
            r7.onFetchDone(r1)
        L59:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.model.ga.fetchInit(com.tencent.mm.plugin.finder.feed.model.internal.n0):void");
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchLoadMore(com.tencent.mm.plugin.finder.feed.model.internal.n0 callback, boolean z16) {
        g32.f6 f6Var;
        kotlin.jvm.internal.o.g(callback, "callback");
        FinderPoiFeedLoader finderPoiFeedLoader = (FinderPoiFeedLoader) this.f102036e.get();
        if (finderPoiFeedLoader == null) {
            return;
        }
        kw5 kw5Var = finderPoiFeedLoader.f101673e;
        pp2.l8 l8Var = finderPoiFeedLoader.f101674f;
        if (kw5Var == null || l8Var == null) {
            f6Var = null;
        } else {
            f6Var = new g32.f6(kw5Var, l8Var, finderPoiFeedLoader.getLastBuffer(), finderPoiFeedLoader.f101675g, finderPoiFeedLoader.getContextObj(), finderPoiFeedLoader.f101677i, finderPoiFeedLoader.f101680o, finderPoiFeedLoader.f101681p, finderPoiFeedLoader.f101691z);
            f6Var.f235461o = 2;
        }
        if (f6Var != null) {
            rg0.j1.d().g(f6Var);
            this.f102037f = callback;
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchRefresh(com.tencent.mm.plugin.finder.feed.model.internal.n0 callback) {
        g32.f6 f6Var;
        kotlin.jvm.internal.o.g(callback, "callback");
        FinderPoiFeedLoader finderPoiFeedLoader = (FinderPoiFeedLoader) this.f102036e.get();
        if (finderPoiFeedLoader == null) {
            return;
        }
        kw5 kw5Var = finderPoiFeedLoader.f101673e;
        pp2.l8 l8Var = finderPoiFeedLoader.f101674f;
        if (kw5Var == null || l8Var == null) {
            f6Var = null;
        } else {
            f6Var = new g32.f6(kw5Var, l8Var, finderPoiFeedLoader.getLastBuffer(), finderPoiFeedLoader.f101675g, finderPoiFeedLoader.getContextObj(), finderPoiFeedLoader.f101677i, finderPoiFeedLoader.f101680o, finderPoiFeedLoader.f101681p, finderPoiFeedLoader.f101691z);
            f6Var.f235461o = 0;
        }
        if (f6Var != null) {
            rg0.j1.d().g(f6Var);
            this.f102037f = callback;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x013d  */
    @Override // com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r12, int r13, java.lang.String r14, com.tencent.mm.modelbase.n1 r15) {
        /*
            Method dump skipped, instructions count: 598
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.model.ga.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }
}
