package com.tencent.mm.plugin.finder.feed.model;

import com.google.android.gms.wearable.WearableStatusCodes;
import com.tencent.mm.plugin.finder.feed.ui.FinderTopicFeedUI;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.i61;

/* loaded from: classes2.dex */
public final class n2 extends com.tencent.mm.plugin.finder.feed.model.internal.p0 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.feed.model.internal.n0 f102333d;

    /* renamed from: e, reason: collision with root package name */
    public final HashSet f102334e = new HashSet();

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderHotWordFeedLoader f102335f;

    public n2(FinderHotWordFeedLoader finderHotWordFeedLoader) {
        this.f102335f = finderHotWordFeedLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void alive() {
        super.alive();
        this.f102335f.f101599f = false;
        rg0.j1.d().a(WearableStatusCodes.UNKNOWN_CAPABILITY, this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void dead() {
        super.dead();
        rg0.j1.d().s(WearableStatusCodes.UNKNOWN_CAPABILITY, this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetch(Object obj, com.tencent.mm.plugin.finder.feed.model.internal.n0 callback, boolean z16) {
        kotlin.jvm.internal.o.g(callback, "callback");
        if (obj instanceof q2) {
            this.f102333d = callback;
            q2 q2Var = (q2) obj;
            q2Var.a();
            this.f102334e.add(q2Var.f102411b);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchInit(com.tencent.mm.plugin.finder.feed.model.internal.n0 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        callback.onFetchDone(new com.tencent.mm.plugin.finder.feed.model.internal.b0());
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchLoadMore(com.tencent.mm.plugin.finder.feed.model.internal.n0 callback, boolean z16) {
        kotlin.jvm.internal.o.g(callback, "callback");
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchRefresh(com.tencent.mm.plugin.finder.feed.model.internal.n0 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j(getTAG(), "errType " + i16 + ", errCode " + i17 + ", errMsg " + str, null);
        if (n1Var == null || !(n1Var instanceof g32.l5)) {
            return;
        }
        boolean zRemove = this.f102334e.remove(n1Var);
        com.tencent.mm.sdk.platformtools.m2.j(getTAG(), "isRemoved :" + zRemove, null);
        if (zRemove) {
            r2 r2Var = new r2(i16, i17, str);
            if (i16 == 0 && i17 == 0) {
                g32.l5 l5Var = (g32.l5) n1Var;
                com.tencent.mm.modelbase.o oVar = l5Var.f235545g;
                com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
                kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderHotWordStreamResp");
                r2Var.setLastBuffer(((i61) fVar).getByteString(2));
                LinkedList linkedListO = l5Var.O();
                ArrayList arrayList = new ArrayList(ph5.d0.q(linkedListO, 10));
                Iterator it = linkedListO.iterator();
                while (it.hasNext()) {
                    FinderItem finderItemA = FinderItem.Companion.a((FinderObject) it.next(), 69632);
                    FinderTopicFeedUI.F.put(Long.valueOf(finderItemA.getId()), finderItemA);
                    arrayList.add(dl2.t.f214868a.p(finderItemA));
                }
                r2Var.setIncrementList(arrayList);
                com.tencent.mm.protobuf.f fVar2 = oVar.f66621b.f66604a;
                kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderHotWordStreamResp");
                r2Var.setHasMore(((i61) fVar2).getInteger(3) != 0);
                com.tencent.mm.sdk.platformtools.m2.j(getTAG(), "onSceneEnd", null);
            }
            com.tencent.mm.plugin.finder.feed.model.internal.n0 n0Var = this.f102333d;
            if (n0Var != null) {
                n0Var.onFetchDone(r2Var);
            }
        }
    }
}
