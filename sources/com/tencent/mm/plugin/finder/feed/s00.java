package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.autogen.events.MemberStatusEvent;

/* loaded from: classes2.dex */
public final class s00 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u00 f103101d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MemberStatusEvent f103102e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s00(u00 u00Var, MemberStatusEvent memberStatusEvent) {
        super(0);
        this.f103101d = u00Var;
        this.f103102e = memberStatusEvent;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0081  */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() {
        /*
            r13 = this;
            com.tencent.mm.autogen.events.MemberStatusEvent r0 = r13.f103102e
            dl.sj r0 = r0.f51841g
            java.lang.String r0 = r0.f214101b
            java.lang.String r1 = "finderUsername"
            kotlin.jvm.internal.o.f(r0, r1)
            com.tencent.mm.plugin.finder.feed.u00 r1 = r13.f103101d
            r1.getClass()
            com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader r2 = r1.f101244s
            if (r2 == 0) goto Lc5
            r3 = 16
            r4 = 0
            r5 = 1
            int r6 = r1.f103273u
            if (r6 == r3) goto L27
            r3 = 23
            if (r6 == r3) goto L27
            r3 = 24
            if (r6 != r3) goto L25
            goto L27
        L25:
            r3 = r4
            goto L28
        L27:
            r3 = r5
        L28:
            if (r3 == 0) goto Lc5
            com.tencent.mm.plugin.finder.feed.r0 r3 = r1.f101373g
            r6 = 0
            if (r3 == 0) goto L35
            androidx.recyclerview.widget.RecyclerView r3 = r3.getRecyclerView()
            r7 = r3
            goto L36
        L35:
            r7 = r6
        L36:
            if (r7 == 0) goto L3d
            androidx.recyclerview.widget.RecyclerView$LayoutManager r3 = r7.getLayoutManager()
            goto L3e
        L3d:
            r3 = r6
        L3e:
            com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer r8 = r2.getDataList()
            java.util.Iterator r8 = r8.iterator()
        L46:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L85
            java.lang.Object r9 = r8.next()
            r10 = r9
            sf2.j5 r10 = (sf2.j5) r10
            boolean r11 = r10 instanceof com.tencent.mm.plugin.finder.model.BaseFinderFeed
            if (r11 == 0) goto L81
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r10 = (com.tencent.mm.plugin.finder.model.BaseFinderFeed) r10
            com.tencent.mm.plugin.finder.storage.FinderItem r11 = r10.getFeedObject()
            boolean r11 = r11.isMemberFeed()
            if (r11 == 0) goto L81
            com.tencent.mm.plugin.finder.storage.FinderItem r11 = r10.getFeedObject()
            java.lang.String r11 = r11.getUserName()
            boolean r11 = kotlin.jvm.internal.o.b(r11, r0)
            if (r11 == 0) goto L81
            com.tencent.mm.plugin.finder.storage.FinderItem r10 = r10.getFeedObject()
            java.util.LinkedList r10 = r10.getMediaList()
            boolean r10 = r10.isEmpty()
            if (r10 == 0) goto L81
            r10 = r5
            goto L82
        L81:
            r10 = r4
        L82:
            if (r10 == 0) goto L46
            goto L86
        L85:
            r9 = r6
        L86:
            if (r9 != 0) goto L89
            goto Lc5
        L89:
            java.lang.String r0 = r1.f101243r
            java.lang.String r4 = "update collection member feed"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r4, r6)
            boolean r0 = r3 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r0 == 0) goto Lc5
            androidx.recyclerview.widget.LinearLayoutManager r3 = (androidx.recyclerview.widget.LinearLayoutManager) r3
            int r8 = r3.w()
            int r9 = r3.y()
            r10 = 0
            r11 = 4
            r12 = 0
            com.tencent.mm.plugin.finder.assist.q0 r0 = j42.a1.g(r7, r8, r9, r10, r11, r12)
            com.tencent.mm.plugin.finder.storage.FeedData r0 = r0.f97003d
            if (r0 == 0) goto Lc5
            long r3 = r0.getFeedId()
            com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader r0 = r1.f101244s
            boolean r5 = r0 instanceof com.tencent.mm.plugin.finder.feed.FinderTopicTimelineUIContract$Loader
            if (r5 == 0) goto Lb6
            com.tencent.mm.plugin.finder.feed.FinderTopicTimelineUIContract$Loader r0 = (com.tencent.mm.plugin.finder.feed.FinderTopicTimelineUIContract$Loader) r0
            goto Lb7
        Lb6:
            r0 = r6
        Lb7:
            if (r0 != 0) goto Lba
            goto Lbc
        Lba:
            r0.f100357i = r3
        Lbc:
            r2.setLastBuffer(r6)
            r2.clearFromCache()
            r1.k0()
        Lc5:
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.s00.invoke():java.lang.Object");
    }
}
