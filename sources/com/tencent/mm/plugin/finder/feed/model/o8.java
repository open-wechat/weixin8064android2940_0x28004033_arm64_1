package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.storage.a20;
import wq4.al2;

/* loaded from: classes2.dex */
public class o8 extends com.tencent.mm.plugin.finder.feed.model.internal.p0 implements c65.b, g32.k3 {

    /* renamed from: d */
    public final h32.j0 f102375d;

    /* renamed from: e */
    public final com.tencent.mm.plugin.finder.feed.model.internal.m0 f102376e;

    /* renamed from: f */
    public pj0.b f102377f;

    /* renamed from: g */
    public final oh5.g f102378g;

    /* renamed from: h */
    public final /* synthetic */ FinderTimelineFeedLoader f102379h;

    public o8(FinderTimelineFeedLoader finderTimelineFeedLoader, h32.j0 streamFetcher, com.tencent.mm.plugin.finder.feed.model.internal.m0 scene) {
        kotlin.jvm.internal.o.g(streamFetcher, "streamFetcher");
        kotlin.jvm.internal.o.g(scene, "scene");
        this.f102379h = finderTimelineFeedLoader;
        this.f102375d = streamFetcher;
        this.f102376e = scene;
        this.f102378g = oh5.h.a(n8.f102346d);
    }

    public void a(e info, int i16) {
        kotlin.jvm.internal.o.g(info, "info");
        FinderTimelineFeedLoader finderTimelineFeedLoader = this.f102379h;
        al2 contextObj = finderTimelineFeedLoader.getContextObj();
        finderTimelineFeedLoader.f(contextObj != null ? contextObj.getInteger(5) : 0, info.f101927e);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void alive() {
        super.alive();
        this.f102377f = b();
    }

    public final pj0.b b() {
        boolean zBooleanValue = ((Boolean) ((oh5.n) this.f102378g).getValue()).booleanValue();
        h32.j0 j0Var = this.f102375d;
        if (zBooleanValue) {
            return new oe2.v3("FinderSingleTaskExecutor#TabType=" + j0Var.f258785g);
        }
        pj0.t tVar = new pj0.t("SingleExecutor#TabType=" + j0Var.f258785g);
        tVar.e();
        return tVar;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void dead() {
        super.dead();
        pj0.b bVar = this.f102377f;
        if (bVar != null) {
            bVar.reset();
        }
        this.f102377f = null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetch(Object obj, com.tencent.mm.plugin.finder.feed.model.internal.n0 callback, boolean z16) {
        kotlin.jvm.internal.o.g(callback, "callback");
        if (obj instanceof p8) {
            l8 l8Var = new l8(this, obj, z16, callback, this.f102379h);
            p8 p8Var = (p8) obj;
            if (p8Var.f102403g && p8Var.f102397a == 1 && ((Boolean) a20.f118939a.l0().p()).booleanValue()) {
                com.tencent.mm.sdk.platformtools.m2.j(getTAG(), "[requestClear] pullType=" + p8Var.f102397a + " clear request.", null);
                pj0.b bVar = this.f102377f;
                if (bVar != null) {
                    bVar.reset();
                }
                this.f102377f = b();
            }
            pj0.b bVar2 = this.f102377f;
            if (bVar2 != null) {
                bVar2.b(((Boolean) ((oh5.n) this.f102378g).getValue()).booleanValue() ? new oe2.t3(l8Var, null, 2, null) : new pj0.r(l8Var, null, 2, null));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:502:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:566:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:611:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:614:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:624:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:638:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:639:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:642:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:643:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:646:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:647:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:650:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:659:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:661:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:677:0x0500  */
    /* JADX WARN: Removed duplicated region for block: B:711:0x0592  */
    /* JADX WARN: Removed duplicated region for block: B:780:0x069d A[LOOP:6: B:751:0x0637->B:780:0x069d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:784:0x06b3  */
    /* JADX WARN: Removed duplicated region for block: B:785:0x06bc  */
    /* JADX WARN: Removed duplicated region for block: B:792:0x06e3  */
    /* JADX WARN: Removed duplicated region for block: B:846:0x080c  */
    /* JADX WARN: Removed duplicated region for block: B:849:0x0813  */
    /* JADX WARN: Removed duplicated region for block: B:870:0x0842  */
    /* JADX WARN: Removed duplicated region for block: B:871:0x0845  */
    /* JADX WARN: Removed duplicated region for block: B:903:0x06a6 A[EDGE_INSN: B:903:0x06a6->B:782:0x06a6 BREAK  A[LOOP:6: B:751:0x0637->B:780:0x069d], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v20, types: [ph5.p0] */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v43, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v45, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r46v0, types: [com.tencent.mm.plugin.finder.feed.model.internal.n0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v49, types: [sf2.c3] */
    /* JADX WARN: Type inference failed for: r6v50, types: [dl2.s] */
    /* JADX WARN: Type inference failed for: r7v24, types: [java.util.List] */
    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void fetchInit(com.tencent.mm.plugin.finder.feed.model.internal.n0 r46) {
        /*
            Method dump skipped, instructions count: 2188
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.model.o8.fetchInit(com.tencent.mm.plugin.finder.feed.model.internal.n0):void");
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchLoadMore(com.tencent.mm.plugin.finder.feed.model.internal.n0 callback, boolean z16) {
        kotlin.jvm.internal.o.g(callback, "callback");
        p8 p8Var = new p8(2, null, 2, null);
        p8Var.f102402f = this.f102379h.f101792v;
        fetch(p8Var, callback, z16);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchRefresh(com.tencent.mm.plugin.finder.feed.model.internal.n0 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        FinderTimelineFeedLoader finderTimelineFeedLoader = this.f102379h;
        int i16 = finderTimelineFeedLoader.f101778e;
        p8 p8Var = new p8(i16, null, 2, null);
        p8Var.f102397a = i16;
        if (i16 == 0) {
            finderTimelineFeedLoader.f101778e = 1;
        }
        com.tencent.mm.sdk.platformtools.m2.j(getTAG(), "[requestRefresh] pullType=" + p8Var.f102397a, null);
        com.tencent.mm.plugin.finder.feed.model.internal.p0.fetch$default(this, p8Var, callback, false, 4, null);
    }

    @Override // c65.b
    public void keep(c65.a p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
    }
}
