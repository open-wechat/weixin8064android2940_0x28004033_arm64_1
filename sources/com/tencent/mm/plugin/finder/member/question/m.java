package com.tencent.mm.plugin.finder.member.question;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class m extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f114410d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f114411e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(s sVar, BaseFinderFeed baseFinderFeed) {
        super(1);
        this.f114410d = sVar;
        this.f114411e = baseFinderFeed;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0090  */
    @Override // di5.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r12) {
        /*
            r11 = this;
            com.tencent.mm.modelbase.f r12 = (com.tencent.mm.modelbase.f) r12
            r0 = 1
            r1 = 0
            if (r12 == 0) goto Le
            boolean r2 = r12.b()
            if (r2 != r0) goto Le
            r2 = r0
            goto Lf
        Le:
            r2 = r1
        Lf:
            r3 = 0
            com.tencent.mm.plugin.finder.member.question.s r4 = r11.f114410d
            if (r2 == 0) goto L6f
            com.tencent.mm.plugin.finder.feed.model.FinderMemberQAFeedLoader r12 = r4.f114422f
            com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer r12 = r12.getDataList()
            java.util.Iterator r12 = r12.iterator()
            r2 = r1
        L1f:
            boolean r5 = r12.hasNext()
            r6 = -1
            if (r5 == 0) goto L51
            java.lang.Object r5 = r12.next()
            sf2.j5 r5 = (sf2.j5) r5
            boolean r7 = r5 instanceof com.tencent.mm.plugin.finder.model.BaseFinderFeed
            if (r7 == 0) goto L4a
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r5 = (com.tencent.mm.plugin.finder.model.BaseFinderFeed) r5
            com.tencent.mm.plugin.finder.storage.FinderItem r5 = r5.getFeedObject()
            long r7 = r5.getId()
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r5 = r11.f114411e
            com.tencent.mm.plugin.finder.storage.FinderItem r5 = r5.getFeedObject()
            long r9 = r5.getId()
            int r5 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r5 != 0) goto L4a
            r5 = r0
            goto L4b
        L4a:
            r5 = r1
        L4b:
            if (r5 == 0) goto L4e
            goto L52
        L4e:
            int r2 = r2 + 1
            goto L1f
        L51:
            r2 = r6
        L52:
            oh5.f0 r12 = oh5.f0.f319900a
            if (r2 == r6) goto L6d
            com.tencent.mm.plugin.finder.member.question.w r0 = r4.f114423g
            if (r0 == 0) goto Lab
            com.tencent.mm.plugin.finder.view.FinderRefreshLayout r0 = r0.a()
            androidx.recyclerview.widget.RecyclerView r0 = r0.getRecyclerView()
            if (r0 == 0) goto Lab
            androidx.recyclerview.widget.c2 r0 = r0.getAdapter()
            if (r0 == 0) goto Lab
            r0.notifyItemChanged(r2)
        L6d:
            r3 = r12
            goto Lab
        L6f:
            com.tencent.mm.ui.MMActivity r2 = r4.f114420d
            int r5 = com.tencent.mm.ui.widget.dialog.c4.f198366n
            com.tencent.mm.ui.widget.dialog.b4 r5 = new com.tencent.mm.ui.widget.dialog.b4
            r5.<init>(r2)
            r2 = 2131690861(0x7f0f056d, float:1.9010778E38)
            r5.b(r2)
            if (r12 == 0) goto L90
            java.lang.String r2 = r12.f66522c
            if (r2 == 0) goto L90
            int r2 = r2.length()
            if (r2 != 0) goto L8c
            r2 = r0
            goto L8d
        L8c:
            r2 = r1
        L8d:
            if (r2 != r0) goto L90
            goto L91
        L90:
            r0 = r1
        L91:
            if (r0 == 0) goto L9d
            com.tencent.mm.ui.MMActivity r12 = r4.f114420d
            r0 = 2131767129(0x7f102f59, float:1.9165467E38)
            java.lang.String r12 = r12.getString(r0)
            goto La5
        L9d:
            if (r12 == 0) goto La1
            java.lang.String r3 = r12.f66522c
        La1:
            kotlin.jvm.internal.o.d(r3)
            r12 = r3
        La5:
            r5.f198353c = r12
            com.tencent.mm.ui.widget.dialog.c4 r3 = r5.c()
        Lab:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.member.question.m.invoke(java.lang.Object):java.lang.Object");
    }
}
