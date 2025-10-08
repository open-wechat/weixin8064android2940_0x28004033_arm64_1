package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.ArrayList;
import java.util.List;
import wq4.a72;
import wq4.al2;
import wq4.hm2;
import wq4.vb5;
import wq4.ws3;

/* loaded from: classes2.dex */
public final class k00 extends com.tencent.mm.plugin.finder.feed.model.internal.y {

    /* renamed from: d */
    public final /* synthetic */ FinderTopicTimelineUIContract$Loader f101302d;

    public k00(FinderTopicTimelineUIContract$Loader finderTopicTimelineUIContract$Loader) {
        this.f101302d = finderTopicTimelineUIContract$Loader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public IResponse callInit() {
        FinderTopicTimelineUIContract$Loader finderTopicTimelineUIContract$Loader = this.f101302d;
        com.tencent.mm.plugin.finder.feed.model.s9 cache = finderTopicTimelineUIContract$Loader.getCache();
        if (cache == null) {
            return new j00(0L, null, 0, 0, "");
        }
        String tag = getTAG();
        StringBuilder sb6 = new StringBuilder("fetchInit size:");
        ArrayList arrayList = cache.f102466a;
        sb6.append(arrayList != null ? Integer.valueOf(arrayList.size()) : null);
        com.tencent.mm.sdk.platformtools.m2.j(tag, sb6.toString(), null);
        j00 j00Var = new j00(arrayList != null ? arrayList.size() : 0L, null, 0, 0, "");
        j00Var.setIncrementList(arrayList);
        List<sf2.j5> incrementList = j00Var.getIncrementList();
        if (incrementList != null) {
            for (sf2.j5 j5Var : incrementList) {
                if (j5Var instanceof BaseFinderFeed) {
                    ((BaseFinderFeed) j5Var).Y0(finderTopicTimelineUIContract$Loader.f100335v);
                }
            }
        }
        com.tencent.mm.plugin.finder.feed.model.d dVar = cache.f102469d;
        if (!(dVar instanceof n10)) {
            return j00Var;
        }
        kotlin.jvm.internal.o.e(dVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.TopicCustomData");
        j00Var.setLastBuffer(((n10) dVar).f102689b);
        return j00Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0042  */
    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.plugin.finder.feed.model.internal.IResponse dealOnSceneEnd(int r15, int r16, java.lang.String r17, com.tencent.mm.modelbase.n1 r18) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.k00.dealOnSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):com.tencent.mm.plugin.finder.feed.model.internal.IResponse");
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public com.tencent.mm.modelbase.n1 genLoadMoreNetScene() {
        FinderTopicTimelineUIContract$Loader finderTopicTimelineUIContract$Loader = this.f101302d;
        int i16 = finderTopicTimelineUIContract$Loader.f100328o;
        String str = finderTopicTimelineUIContract$Loader.f100329p;
        String strT = finderTopicTimelineUIContract$Loader.f100359n;
        if (strT == null) {
            strT = ah0.v.t(finderTopicTimelineUIContract$Loader.f100357i);
        }
        String str2 = strT;
        long j16 = finderTopicTimelineUIContract$Loader.f100337x;
        String str3 = finderTopicTimelineUIContract$Loader.f100338y;
        int i17 = finderTopicTimelineUIContract$Loader.f100339z;
        a72 a72Var = finderTopicTimelineUIContract$Loader.f100331r;
        long j17 = finderTopicTimelineUIContract$Loader.f100357i;
        com.tencent.mm.protobuf.g lastBuffer = finderTopicTimelineUIContract$Loader.getLastBuffer();
        hm2 hm2Var = finderTopicTimelineUIContract$Loader.f100332s;
        vb5 vb5Var = finderTopicTimelineUIContract$Loader.f100358m;
        al2 contextObj = finderTopicTimelineUIContract$Loader.getContextObj();
        long j18 = finderTopicTimelineUIContract$Loader.f100330q;
        com.tencent.mm.protobuf.g gVar = finderTopicTimelineUIContract$Loader.A;
        return new com.tencent.mm.plugin.finder.feed.model.n9(i16, str, str2, j16, str3, i17, a72Var, Long.valueOf(j17), lastBuffer, hm2Var, np2.c.f(finderTopicTimelineUIContract$Loader.getContextObj()), 0, vb5Var, 2, contextObj, null, j18, gVar, 0, null, 821248, null).a();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public com.tencent.mm.modelbase.n1 genRefreshNetScene() {
        FinderTopicTimelineUIContract$Loader finderTopicTimelineUIContract$Loader = this.f101302d;
        int i16 = finderTopicTimelineUIContract$Loader.f100328o;
        if (i16 == 5) {
            return new g32.r5(finderTopicTimelineUIContract$Loader.f100329p, finderTopicTimelineUIContract$Loader.f100330q, finderTopicTimelineUIContract$Loader.A, Long.valueOf(finderTopicTimelineUIContract$Loader.f100357i), finderTopicTimelineUIContract$Loader.f100328o, (com.tencent.mm.protobuf.g) null, finderTopicTimelineUIContract$Loader.getContextObj(), (String) null, (ws3) null, 384, (kotlin.jvm.internal.i) null);
        }
        if ((i16 == 16 || i16 == 23 || i16 == 24) && finderTopicTimelineUIContract$Loader.getCache() == null) {
            return new g32.r5(finderTopicTimelineUIContract$Loader.f100329p, finderTopicTimelineUIContract$Loader.f100330q, Long.valueOf(finderTopicTimelineUIContract$Loader.f100357i), finderTopicTimelineUIContract$Loader.f100328o, finderTopicTimelineUIContract$Loader.getLastBuffer(), finderTopicTimelineUIContract$Loader.getContextObj(), null, null, finderTopicTimelineUIContract$Loader.f100336w, finderTopicTimelineUIContract$Loader.A, null, com.tencent.mm.plugin.appbrand.jsapi.pay.j0.CTRL_INDEX, null);
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public List getCmdIds() {
        return ph5.b0.c(817);
    }
}
