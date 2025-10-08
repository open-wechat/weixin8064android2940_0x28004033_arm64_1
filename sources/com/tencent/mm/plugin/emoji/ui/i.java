package com.tencent.mm.plugin.emoji.ui;

import com.tencent.mm.storage.emotion.EmojiInfo;

/* loaded from: classes10.dex */
public class i implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ EmojiInfo f92610a;

    /* renamed from: b */
    public final /* synthetic */ EmojiAddCustomDialogUI f92611b;

    public i(EmojiAddCustomDialogUI emojiAddCustomDialogUI, EmojiInfo emojiInfo) {
        this.f92611b = emojiAddCustomDialogUI;
        this.f92610a = emojiInfo;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00cc  */
    @Override // a65.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object call(java.lang.Object r21) {
        /*
            r20 = this;
            r0 = r20
            r1 = r21
            com.tencent.mm.modelbase.f r1 = (com.tencent.mm.modelbase.f) r1
            int r2 = r1.f66520a
            int r3 = r1.f66521b
            r4 = 0
            r5 = -434(0xfffffffffffffe4e, float:NaN)
            java.lang.String r6 = "MicroMsg.emoji.EmojiAddCustomDialogUI"
            com.tencent.mm.plugin.emoji.ui.EmojiAddCustomDialogUI r7 = r0.f92611b
            if (r3 != r5) goto L6f
            java.lang.String r1 = "[cpan] save emoji onSceneEnd error over size."
            com.tencent.mm.sdk.platformtools.m2.j(r6, r1, r4)
            rg0.b0 r1 = rg0.j1.u()
            com.tencent.mm.storage.r2 r1 = r1.d()
            com.tencent.mm.storage.y2 r2 = com.tencent.mm.storage.y2.USERINFO_EMOJI_SYNC_CUSTOM_EMOJI_BATCH_DOWNLOAD_BOOLEAN
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            r1.x(r2, r3)
            r7.I6()
            r7.N6(r4)
            com.tencent.mm.plugin.report.service.g0 r1 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            int r2 = r7.f92295h
            java.lang.Integer r8 = java.lang.Integer.valueOf(r2)
            com.tencent.mm.storage.emotion.EmojiInfo r2 = r7.f92298n
            java.lang.String r9 = r2.getMd5()
            com.tencent.mm.storage.emotion.EmojiInfo r2 = r7.f92298n
            java.lang.String r10 = r2.field_designerID
            java.lang.String r11 = r2.field_groupId
            r2 = 1
            java.lang.Integer r12 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r2)
            com.tencent.mm.storage.emotion.EmojiInfo r2 = r7.f92298n
            int r2 = r2.field_size
            java.lang.Integer r14 = java.lang.Integer.valueOf(r2)
            java.lang.String r15 = r7.f92296i
            com.tencent.mm.storage.emotion.EmojiInfo r2 = r7.f92298n
            java.lang.String r2 = r2.field_activityid
            java.lang.String r3 = r7.f92297m
            java.lang.String r18 = r7.L6()
            java.lang.String r19 = ""
            r16 = r2
            r17 = r3
            java.lang.Object[] r2 = new java.lang.Object[]{r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19}
            r3 = 10431(0x28bf, float:1.4617E-41)
            r1.c(r3, r2)
            goto Le8
        L6f:
            if (r2 != 0) goto Ld0
            if (r3 != 0) goto Ld0
            java.lang.String r2 = "[cpan] save emoji onSceneEnd ok."
            com.tencent.mm.sdk.platformtools.m2.j(r6, r2, r4)
            com.tencent.mm.protobuf.f r1 = r1.f66523d
            wq4.dc r1 = (wq4.dc) r1
            if (r1 == 0) goto La7
            java.util.LinkedList r2 = r1.f397272e
            if (r2 == 0) goto La7
            int r3 = r2.size()
            if (r3 <= 0) goto La7
            java.util.Iterator r2 = r2.iterator()
        L8c:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto La7
            java.lang.Object r3 = r2.next()
            wq4.af0 r3 = (wq4.af0) r3
            com.tencent.mm.storage.emotion.EmojiInfo r5 = r0.f92610a
            java.lang.String r5 = r5.getMd5()
            java.lang.String r8 = r3.f394713d
            boolean r5 = r5.equals(r8)
            if (r5 == 0) goto L8c
            goto La8
        La7:
            r3 = r4
        La8:
            if (r1 == 0) goto Lcc
            java.util.LinkedList r1 = r1.f397271d
            if (r1 == 0) goto Lcc
            int r2 = r1.size()
            if (r2 <= 0) goto Lcc
            int r1 = r1.size()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "upload size is %d"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r2, r1)
            int r1 = com.tencent.mm.plugin.emoji.ui.EmojiAddCustomDialogUI.G
            r7.K6(r3)
            goto Le8
        Lcc:
            com.tencent.mm.plugin.emoji.ui.EmojiAddCustomDialogUI.G6(r7, r4, r3)
            goto Le8
        Ld0:
            r2 = -2049(0xfffffffffffff7ff, float:NaN)
            if (r3 != r2) goto Le1
            android.content.Context r1 = r7.f92301q
            r2 = 2131760225(0x7f101461, float:1.9151464E38)
            java.lang.String r1 = r1.getString(r2)
            r7.H6(r1)
            goto Le8
        Le1:
            java.lang.String r1 = r1.f66522c
            int r2 = com.tencent.mm.plugin.emoji.ui.EmojiAddCustomDialogUI.G
            r7.H6(r1)
        Le8:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.emoji.ui.i.call(java.lang.Object):java.lang.Object");
    }
}
