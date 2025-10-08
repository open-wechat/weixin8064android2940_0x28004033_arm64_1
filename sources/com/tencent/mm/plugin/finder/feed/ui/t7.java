package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes3.dex */
public final class t7 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ FinderLiveAnchorCommentManagerUI f104748a;

    public t7(FinderLiveAnchorCommentManagerUI finderLiveAnchorCommentManagerUI) {
        this.f104748a = finderLiveAnchorCommentManagerUI;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0072  */
    @Override // a65.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object call(java.lang.Object r12) {
        /*
            r11 = this;
            com.tencent.mm.modelbase.f r12 = (com.tencent.mm.modelbase.f) r12
            int r0 = r12.f66520a
            com.tencent.mm.plugin.finder.feed.ui.FinderLiveAnchorCommentManagerUI r1 = r11.f104748a
            if (r0 != 0) goto Ld3
            int r0 = r12.f66521b
            if (r0 != 0) goto Ld3
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            com.tencent.mm.protobuf.f r2 = r12.f66523d
            wq4.un1 r2 = (wq4.un1) r2
            r3 = 1
            java.util.LinkedList r2 = r2.getList(r3)
            java.lang.String r4 = "getRoom_manager_list(...)"
            kotlin.jvm.internal.o.f(r2, r4)
            java.util.Iterator r2 = r2.iterator()
        L23:
            boolean r4 = r2.hasNext()
            r5 = 2
            if (r4 == 0) goto Lb0
            java.lang.Object r4 = r2.next()
            wq4.w02 r4 = (wq4.w02) r4
            wq4.kr1 r6 = new wq4.kr1
            r6.<init>()
            r7 = 0
            java.lang.String r8 = r4.getString(r7)
            r6.set(r7, r8)
            int r8 = r4.getInteger(r3)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r6.set(r5, r8)
            int r8 = r4.getInteger(r3)
            r9 = 0
            if (r8 != r5) goto L5d
            com.tencent.mm.protobuf.f r8 = r4.getCustom(r5)
            wq4.th1 r8 = (wq4.th1) r8
            if (r8 == 0) goto L72
            r10 = 6
            java.lang.String r8 = r8.getString(r10)
            goto L73
        L5d:
            com.tencent.mm.protobuf.f r8 = r4.getCustom(r5)
            wq4.th1 r8 = (wq4.th1) r8
            if (r8 == 0) goto L72
            com.tencent.mm.protobuf.f r8 = r8.getCustom(r7)
            com.tencent.mm.protocal.protobuf.FinderContact r8 = (com.tencent.mm.protocal.protobuf.FinderContact) r8
            if (r8 == 0) goto L72
            java.lang.String r8 = r8.getNickname()
            goto L73
        L72:
            r8 = r9
        L73:
            r6.set(r3, r8)
            r8 = 3
            java.lang.Integer r10 = java.lang.Integer.valueOf(r7)
            r6.set(r8, r10)
            com.tencent.mm.protobuf.f r8 = r4.getCustom(r5)
            wq4.th1 r8 = (wq4.th1) r8
            if (r8 == 0) goto L92
            com.tencent.mm.protobuf.f r7 = r8.getCustom(r7)
            com.tencent.mm.protocal.protobuf.FinderContact r7 = (com.tencent.mm.protocal.protobuf.FinderContact) r7
            if (r7 == 0) goto L92
            java.lang.String r9 = r7.getHeadUrl()
        L92:
            r7 = 4
            r6.set(r7, r9)
            com.tencent.mm.protobuf.f r4 = r4.getCustom(r5)
            wq4.th1 r4 = (wq4.th1) r4
            if (r4 == 0) goto La3
            r5 = 7
            int r7 = r4.getInteger(r5)
        La3:
            r4 = 5
            java.lang.Integer r5 = java.lang.Integer.valueOf(r7)
            r6.set(r4, r5)
            r0.add(r6)
            goto L23
        Lb0:
            com.tencent.mm.protobuf.f r2 = r12.f66523d
            wq4.un1 r2 = (wq4.un1) r2
            int r2 = r2.getInteger(r5)
            r1.f103518t = r2
            java.util.LinkedList r2 = r1.f103519u
            r2.clear()
            com.tencent.mm.protobuf.f r12 = r12.f66523d
            wq4.un1 r12 = (wq4.un1) r12
            java.util.LinkedList r12 = r12.getList(r3)
            r2.addAll(r12)
            com.tencent.mm.plugin.finder.feed.ui.r7 r12 = new com.tencent.mm.plugin.finder.feed.ui.r7
            r12.<init>(r1, r0)
            ah0.v.V(r12)
            goto Lf1
        Ld3:
            androidx.appcompat.app.AppCompatActivity r12 = r1.getContext()
            androidx.appcompat.app.AppCompatActivity r0 = r1.getContext()
            android.content.res.Resources r0 = r0.getResources()
            r2 = 2131764630(0x7f102596, float:1.9160399E38)
            java.lang.String r0 = r0.getString(r2)
            tw4.u7.g(r12, r0)
            com.tencent.mm.plugin.finder.feed.ui.s7 r12 = new com.tencent.mm.plugin.finder.feed.ui.s7
            r12.<init>(r1)
            ah0.v.V(r12)
        Lf1:
            oh5.f0 r12 = oh5.f0.f319900a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.ui.t7.call(java.lang.Object):java.lang.Object");
    }
}
