package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.kf3;
import wq4.lf3;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class mn extends com.tencent.mm.plugin.finder.feed.model.internal.x {

    /* renamed from: d */
    public com.tencent.mm.protobuf.g f101518d;

    /* renamed from: e */
    public int f101519e;

    /* renamed from: f */
    public final /* synthetic */ FinderProfileTemplateLoader f101520f;

    public mn(FinderProfileTemplateLoader finderProfileTemplateLoader) {
        this.f101520f = finderProfileTemplateLoader;
        com.tencent.mm.plugin.finder.feed.model.s9 cache = finderProfileTemplateLoader.getCache();
        this.f101518d = cache != null ? cache.f102467b : null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse dealOnSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.i iVar, com.tencent.mm.protobuf.f fVar) {
        ln lnVar = (i16 == 0 && i17 == 0) ? ln.f101445e : ln.f101446f;
        FinderProfileTemplateLoader finderProfileTemplateLoader = this.f101520f;
        finderProfileTemplateLoader.getClass();
        finderProfileTemplateLoader.f100300e = lnVar;
        ArrayList arrayList = null;
        if (!(fVar instanceof lf3) || i16 != 0 || i17 != 0) {
            return null;
        }
        kn knVar = new kn(finderProfileTemplateLoader, i16, i17, str);
        lf3 lf3Var = (lf3) fVar;
        LinkedList<vr2> list = lf3Var.getList(1);
        if (list != null) {
            arrayList = new ArrayList(ph5.d0.q(list, 10));
            for (vr2 vr2Var : list) {
                kotlin.jvm.internal.o.d(vr2Var);
                arrayList.add(new sf2.c5(vr2Var));
            }
        }
        knVar.setIncrementList(arrayList);
        knVar.setHasMore(lf3Var.getInteger(3) != 0);
        knVar.setNeedClear(this.f101519e == 0);
        knVar.setPullType(this.f101519e);
        this.f101518d = lf3Var.getByteString(2);
        return knVar;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x, com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchInit(com.tencent.mm.plugin.finder.feed.model.internal.n0 callback) {
        Object obj;
        kotlin.jvm.internal.o.g(callback, "callback");
        FinderProfileTemplateLoader finderProfileTemplateLoader = this.f101520f;
        com.tencent.mm.plugin.finder.feed.model.s9 cache = finderProfileTemplateLoader.getCache();
        if (cache == null || (obj = cache.f102466a) == null) {
            obj = ph5.p0.f327427d;
        }
        com.tencent.mm.sdk.platformtools.m2.j(getTAG(), "[fetchInit] ret=" + obj, null);
        kn knVar = new kn(finderProfileTemplateLoader, 0, 0, "");
        knVar.setIncrementList(obj);
        com.tencent.mm.plugin.finder.feed.model.s9 cache2 = finderProfileTemplateLoader.getCache();
        knVar.setLastBuffer(cache2 != null ? cache2.f102467b : null);
        knVar.setPullType(1000);
        callback.onFetchDone(knVar);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x, com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchLoadMore(com.tencent.mm.plugin.finder.feed.model.internal.n0 callback, boolean z16) {
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f101519e = 2;
        super.fetchLoadMore(callback, z16);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genLoadMoreCgi() {
        kf3 kf3Var = new kf3();
        kf3Var.set(2, this.f101520f.f100299d);
        kf3Var.set(1, g32.i4.f235504a.a(10923));
        kf3Var.set(3, this.f101518d);
        return kf3Var.d();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genRefreshCgi() {
        kf3 kf3Var = new kf3();
        FinderProfileTemplateLoader finderProfileTemplateLoader = this.f101520f;
        kf3Var.set(2, finderProfileTemplateLoader.f100299d);
        kf3Var.set(1, g32.i4.f235504a.b(10923, finderProfileTemplateLoader.getContextObj()));
        kf3Var.set(3, this.f101518d);
        return kf3Var.d();
    }
}
