package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import wq4.ss0;
import wq4.us0;

/* loaded from: classes2.dex */
public final class y7 extends com.tencent.mm.plugin.finder.feed.model.internal.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSelfHistoryLoader f102616d;

    public y7(FinderSelfHistoryLoader finderSelfHistoryLoader) {
        this.f102616d = finderSelfHistoryLoader;
    }

    public final long b(sf2.j5 j5Var) {
        ss0 ss0Var;
        us0 us0Var;
        if (j5Var instanceof BaseFinderFeed) {
            return ((BaseFinderFeed) j5Var).getFeedObject().getLastPlayTime();
        }
        if (!(j5Var instanceof sf2.c0) || (ss0Var = (ss0) ((sf2.c0) j5Var).f355283d.getCustom(2)) == null || (us0Var = (us0) ss0Var.getCustom(23)) == null) {
            return -1L;
        }
        return us0Var.getLong(2);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse callInit() {
        com.tencent.mm.sdk.platformtools.m2.j(getTAG(), "fetchInit", null);
        z7 z7Var = new z7(0, 0, "", 7);
        FinderSelfHistoryLoader finderSelfHistoryLoader = this.f102616d;
        if (finderSelfHistoryLoader.f101773e) {
            s9 cache = finderSelfHistoryLoader.getCache();
            z7Var.setIncrementList(cache != null ? cache.f102466a : null);
            s9 cache2 = finderSelfHistoryLoader.getCache();
            z7Var.setLastBuffer(cache2 != null ? cache2.f102467b : null);
        } else {
            z7Var.setIncrementList(cl2.d0.i(cl2.e0.f24667a, 32, null, 2, null));
        }
        return z7Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.plugin.finder.feed.model.internal.IResponse dealOnSceneEnd(int r17, int r18, java.lang.String r19, com.tencent.mm.modelbase.i r20, com.tencent.mm.protobuf.f r21) {
        /*
            Method dump skipped, instructions count: 443
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.model.y7.dealOnSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.i, com.tencent.mm.protobuf.f):com.tencent.mm.plugin.finder.feed.model.internal.IResponse");
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genLoadMoreCgi() {
        FinderSelfHistoryLoader finderSelfHistoryLoader = this.f102616d;
        int i16 = finderSelfHistoryLoader.f101772d;
        int i17 = 1;
        if (i16 != 0) {
            if (i16 == 1) {
                i17 = 3;
            } else if (i16 == 2) {
                i17 = 2;
            }
        }
        com.tencent.mm.protobuf.g lastBuffer = finderSelfHistoryLoader.getLastBuffer();
        return new g32.i1(i16, i17, lastBuffer != null ? lastBuffer.i() : null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genRefreshCgi() {
        int i16 = this.f102616d.f101772d;
        int i17 = 1;
        if (i16 != 0) {
            if (i16 == 1) {
                i17 = 3;
            } else if (i16 == 2) {
                i17 = 2;
            }
        }
        return new g32.i1(i16, i17, null);
    }
}
