package com.tencent.mm.plugin.finder.feed.model;

import java.util.List;

/* loaded from: classes2.dex */
public final class a5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f101827d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderMemberQAFeedLoader f101828e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a5(List list, FinderMemberQAFeedLoader finderMemberQAFeedLoader) {
        super(1);
        this.f101827d = list;
        this.f101828e = finderMemberQAFeedLoader;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0043  */
    @Override // di5.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r10) {
        /*
            r9 = this;
            com.tencent.mm.plugin.finder.storage.FinderItem r10 = (com.tencent.mm.plugin.finder.storage.FinderItem) r10
            java.lang.String r0 = "removeIt"
            kotlin.jvm.internal.o.g(r10, r0)
            java.util.List r0 = r9.f101827d
            java.util.Iterator r0 = r0.iterator()
        Ld:
            boolean r1 = r0.hasNext()
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L47
            java.lang.Object r1 = r0.next()
            r4 = r1
            com.tencent.mm.plugin.finder.storage.FinderItem r4 = (com.tencent.mm.plugin.finder.storage.FinderItem) r4
            long r5 = r4.getLocalId()
            long r7 = r10.getLocalId()
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 == 0) goto L43
            long r5 = r4.field_id
            r7 = 0
            int r7 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r7 == 0) goto L36
            long r7 = r10.field_id
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 == 0) goto L43
        L36:
            int r4 = r4.getCreateTime()
            int r5 = r10.getCreateTime()
            if (r4 != r5) goto L41
            goto L43
        L41:
            r4 = r2
            goto L44
        L43:
            r4 = r3
        L44:
            if (r4 == 0) goto Ld
            goto L48
        L47:
            r1 = 0
        L48:
            com.tencent.mm.plugin.finder.storage.FinderItem r1 = (com.tencent.mm.plugin.finder.storage.FinderItem) r1
            boolean r0 = r10.isQAFeed()
            if (r0 == 0) goto L66
            wq4.v04 r10 = r10.getPostInfo()
            r0 = 19
            java.lang.String r10 = r10.getString(r0)
            com.tencent.mm.plugin.finder.feed.model.FinderMemberQAFeedLoader r0 = r9.f101828e
            java.lang.String r0 = r0.f101652d
            boolean r10 = kotlin.jvm.internal.o.b(r10, r0)
            if (r10 == 0) goto L66
            if (r1 == 0) goto L67
        L66:
            r2 = r3
        L67:
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r2)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.model.a5.invoke(java.lang.Object):java.lang.Object");
    }
}
