package com.tencent.mm.plugin.finder.feed.ui.commentimage;

/* loaded from: classes2.dex */
public final class h0 implements k75.c {

    /* renamed from: a */
    public final /* synthetic */ FinderCommentImageFlowUI f104086a;

    public h0(FinderCommentImageFlowUI finderCommentImageFlowUI) {
        this.f104086a = finderCommentImageFlowUI;
    }

    @Override // k75.c
    public void a(boolean z16) {
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0091  */
    @Override // k75.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onLoadMore() {
        /*
            r26 = this;
            r0 = r26
            com.tencent.mm.plugin.finder.feed.ui.commentimage.FinderCommentImageFlowUI r1 = r0.f104086a
            int r2 = com.tencent.mm.plugin.finder.feed.ui.commentimage.FinderCommentImageFlowUI.R
            com.tencent.mm.plugin.finder.feed.ui.commentimage.b1 r1 = r1.U6()
            com.tencent.mm.plugin.finder.feed.ui.commentimage.FinderCommentImageFlowUI r2 = r0.f104086a
            r1.getClass()
            java.lang.String r3 = "context"
            kotlin.jvm.internal.o.g(r2, r3)
            com.tencent.mm.protobuf.g r3 = r1.f104063p
            r4 = 0
            if (r3 != 0) goto L20
            java.lang.String r3 = "FinderCommentImageFlowViewModel"
            java.lang.String r5 = "loadMoreImageComment: lastBuffer is null"
            com.tencent.mm.sdk.platformtools.m2.e(r3, r5, r4)
        L20:
            g32.z3 r3 = new g32.z3
            com.tencent.mm.plugin.finder.storage.FinderItem r5 = r1.B3()
            long r7 = r5.getId()
            com.tencent.mm.plugin.finder.storage.FinderItem r5 = r1.B3()
            java.lang.String r9 = r5.getObjectNonceId()
            d05.z r5 = d05.z.f207384a
            d05.v r6 = r5.a(r2)
            java.lang.Class<com.tencent.mm.plugin.finder.viewmodel.component.jz> r10 = com.tencent.mm.plugin.finder.viewmodel.component.jz.class
            androidx.lifecycle.c1 r6 = r6.a(r10)
            com.tencent.mm.plugin.finder.viewmodel.component.jz r6 = (com.tencent.mm.plugin.finder.viewmodel.component.jz) r6
            r11 = 0
            if (r6 == 0) goto L47
            int r6 = r6.f126830m
            r12 = r6
            goto L48
        L47:
            r12 = r11
        L48:
            int r13 = r1.f104056f
            com.tencent.mm.plugin.finder.storage.FinderItem r6 = r1.B3()
            java.lang.String r14 = r6.getUserName()
            com.tencent.mm.protobuf.g r15 = r1.f104063p
            r16 = 0
            r17 = 0
            r19 = 0
            d05.v r5 = r5.a(r2)
            androidx.lifecycle.c1 r5 = r5.a(r10)
            com.tencent.mm.plugin.finder.viewmodel.component.jz r5 = (com.tencent.mm.plugin.finder.viewmodel.component.jz) r5
            if (r5 == 0) goto L6b
            wq4.al2 r5 = r5.J3()
            goto L6c
        L6b:
            r5 = r4
        L6c:
            r20 = 1
            boolean r6 = j42.s.e(r2)
            r10 = 1
            if (r6 == 0) goto L91
            com.tencent.mm.plugin.finder.storage.FinderItem r6 = r1.B3()
            boolean r6 = r6.isChosenComment()
            if (r6 == 0) goto L91
            com.tencent.mm.plugin.finder.feed.g7 r6 = r1.f104058h
            if (r6 == 0) goto L8b
            boolean r6 = r6.a()
            if (r6 != r10) goto L8b
            r6 = r10
            goto L8c
        L8b:
            r6 = r11
        L8c:
            if (r6 == 0) goto L91
            r21 = r10
            goto L93
        L91:
            r21 = r11
        L93:
            wq4.h47 r11 = r1.f104059i
            if (r11 == 0) goto Ld0
            r22 = 2
            r23 = 448(0x1c0, float:6.28E-43)
            r24 = 0
            r6 = r3
            r4 = r10
            r10 = r12
            r25 = r11
            r11 = r13
            r12 = r14
            r13 = r15
            r14 = r16
            r15 = r17
            r17 = r19
            r18 = r5
            r19 = r20
            r20 = r21
            r21 = r25
            r6.<init>(r7, r9, r10, r11, r12, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24)
            ma5.g r3 = r3.j()
            com.tencent.mm.plugin.finder.feed.ui.commentimage.w0 r5 = new com.tencent.mm.plugin.finder.feed.ui.commentimage.w0
            r5.<init>(r1)
            ma5.g r3 = r3.i(r5)
            com.tencent.mm.plugin.finder.feed.ui.commentimage.x0 r5 = new com.tencent.mm.plugin.finder.feed.ui.commentimage.x0
            r5.<init>(r1)
            ma5.g r1 = r3.s(r5)
            r1.m(r2)
            return r4
        Ld0:
            java.lang.String r1 = "sortType"
            kotlin.jvm.internal.o.o(r1)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.ui.commentimage.h0.onLoadMore():boolean");
    }
}
