package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.plugin.finder.feed.gp;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class wg extends gp {
    public final /* synthetic */ MMActivity K;
    public final /* synthetic */ String L;
    public final /* synthetic */ FinderProfileLongFeedTimelineUI M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wg(MMActivity mMActivity, String str, boolean z16, long j16, FinderProfileLongFeedTimelineUI finderProfileLongFeedTimelineUI) {
        super(mMActivity, str, z16, j16, false, 0L, "", 0, "", null, "");
        this.K = mMActivity;
        this.L = str;
        this.M = finderProfileLongFeedTimelineUI;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // com.tencent.mm.plugin.finder.feed.gp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader o() {
        /*
            r10 = this;
            com.tencent.mm.ui.MMActivity r0 = r10.K
            boolean r1 = j45.t.b(r0)
            r2 = 0
            r3 = 1
            if (r1 != 0) goto L25
            com.tencent.mm.plugin.finder.storage.a20 r1 = com.tencent.mm.plugin.finder.storage.a20.f118939a
            oh5.g r1 = com.tencent.mm.plugin.finder.storage.a20.K7
            oh5.n r1 = (oh5.n) r1
            java.lang.Object r1 = r1.getValue()
            o32.g r1 = (o32.g) r1
            java.lang.Object r1 = r1.p()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            if (r1 != r3) goto L23
            goto L25
        L23:
            r9 = r2
            goto L26
        L25:
            r9 = r3
        L26:
            com.tencent.mm.plugin.finder.feed.model.FinderProfileLiveUserPageTimeLineLoader r1 = new com.tencent.mm.plugin.finder.feed.model.FinderProfileLiveUserPageTimeLineLoader
            java.lang.String r5 = r10.L
            java.lang.String r6 = np2.c.e(r0)
            r7 = 1
            d05.z r3 = d05.z.f207384a
            d05.v r3 = r3.a(r0)
            java.lang.Class<com.tencent.mm.plugin.finder.viewmodel.component.jz> r4 = com.tencent.mm.plugin.finder.viewmodel.component.jz.class
            androidx.lifecycle.c1 r3 = r3.a(r4)
            com.tencent.mm.plugin.finder.viewmodel.component.jz r3 = (com.tencent.mm.plugin.finder.viewmodel.component.jz) r3
            wq4.al2 r8 = r3.J3()
            r4 = r1
            r4.<init>(r5, r6, r7, r8, r9)
            android.content.Intent r0 = r0.getIntent()
            java.lang.String r3 = "getIntent(...)"
            kotlin.jvm.internal.o.f(r0, r3)
            r1.initFromCache(r0)
            com.tencent.mm.plugin.finder.feed.ui.FinderProfileLongFeedTimelineUI r0 = r10.M
            android.content.Intent r0 = r0.getIntent()
            java.lang.String r3 = "KEY_FROM_PROFILE"
            boolean r0 = r0.getBooleanExtra(r3, r2)
            if (r0 == 0) goto L62
            r1.requestRefresh()
        L62:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.ui.wg.o():com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader");
    }
}
