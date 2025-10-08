package com.tencent.mm.plugin.finder.service;

/* loaded from: classes2.dex */
public final class l2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f118668d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f118669e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m2 f118670f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f118671g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f118672h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f118673i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(int i16, String str, m2 m2Var, String str2, int i17, int i18) {
        super(0);
        this.f118668d = i16;
        this.f118669e = str;
        this.f118670f = m2Var;
        this.f118671g = str2;
        this.f118672h = i17;
        this.f118673i = i18;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0039  */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() {
        /*
            r14 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "recordPreloadFeed commentScene:"
            r0.<init>(r1)
            int r1 = r14.f118668d
            r0.append(r1)
            r2 = 32
            r0.append(r2)
            java.lang.String r2 = r14.f118669e
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r3 = "FinderFeedDetailService"
            r4 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r4)
            com.tencent.mm.plugin.finder.service.m2 r0 = r14.f118670f
            com.tencent.mm.sdk.platformtools.c0 r5 = r0.f118695d
            java.lang.Object r5 = r5.b(r2)
            com.tencent.mm.protocal.protobuf.FinderObject r5 = (com.tencent.mm.protocal.protobuf.FinderObject) r5
            if (r5 == 0) goto L39
            com.tencent.mm.plugin.finder.storage.o30 r6 = com.tencent.mm.plugin.finder.storage.FinderItem.Companion
            r7 = 0
            com.tencent.mm.plugin.finder.storage.FinderItem r6 = r6.a(r5, r7)
            boolean r6 = r6.isUrlValid()
            if (r6 != 0) goto L3a
        L39:
            r7 = 1
        L3a:
            oh5.f0 r6 = oh5.f0.f319900a
            int r8 = r14.f118673i
            if (r7 == 0) goto Lb9
            java.lang.Runnable r5 = r0.f118701m
            java.util.concurrent.CopyOnWriteArraySet r7 = r0.f118702n
            java.lang.String r9 = r14.f118671g
            if (r5 == 0) goto L9e
            com.tencent.mm.plugin.finder.service.y1 r5 = new com.tencent.mm.plugin.finder.service.y1
            r5.<init>(r2, r9)
            r7.add(r5)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r10 = "recordPreloadFeed \u805a\u5408 commentScene:"
            r5.<init>(r10)
            r5.append(r1)
            java.lang.String r10 = " feedId:"
            r5.append(r10)
            r5.append(r2)
            java.lang.String r10 = " list:"
            r5.append(r10)
            java.util.concurrent.CopyOnWriteArraySet r10 = r0.f118700i
            java.util.ArrayList r11 = new java.util.ArrayList
            r12 = 10
            int r12 = ph5.d0.q(r10, r12)
            r11.<init>(r12)
            java.util.Iterator r10 = r10.iterator()
        L78:
            boolean r12 = r10.hasNext()
            if (r12 == 0) goto L93
            java.lang.Object r12 = r10.next()
            java.lang.Long r12 = (java.lang.Long) r12
            kotlin.jvm.internal.o.d(r12)
            long r12 = r12.longValue()
            java.lang.String r12 = ah0.v.t(r12)
            r11.add(r12)
            goto L78
        L93:
            r5.append(r11)
            java.lang.String r5 = r5.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r5, r4)
            r4 = r6
        L9e:
            if (r4 != 0) goto Lc4
            com.tencent.mm.plugin.finder.service.y1 r3 = new com.tencent.mm.plugin.finder.service.y1
            r3.<init>(r2, r9)
            r7.add(r3)
            com.tencent.mm.plugin.finder.service.k2 r2 = new com.tencent.mm.plugin.finder.service.k2
            int r3 = r14.f118672h
            r2.<init>(r0, r1, r3, r8)
            r0.f118701m = r2
            java.util.regex.Pattern r0 = ah0.v.f3296a
            r0 = 300(0x12c, double:1.48E-321)
            com.tencent.mm.sdk.platformtools.x3.i(r2, r0)
            goto Lc4
        Lb9:
            if (r5 == 0) goto Lc4
            java.util.List r2 = ph5.b0.c(r5)
            com.tencent.mm.plugin.finder.service.c2 r0 = r0.f118696e
            r0.a(r1, r2, r8)
        Lc4:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.service.l2.invoke():java.lang.Object");
    }
}
