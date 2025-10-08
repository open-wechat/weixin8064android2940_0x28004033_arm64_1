package com.tencent.mm.plugin.emoji.ui;

import com.tencent.mm.storage.emotion.EmojiInfo;

/* loaded from: classes10.dex */
public class j implements kq.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f92620a;

    public j(k kVar) {
        this.f92620a = kVar;
    }

    @Override // kq.i
    public void onResult(int i16, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiAddCustomDialogUI", "upload result: errorType=%d, md5=%s", Integer.valueOf(i16), str);
        k kVar = this.f92620a;
        if (i16 == 0) {
            EmojiAddCustomDialogUI.G6(kVar.f92635b, str, kVar.f92634a);
            return;
        }
        if (i16 == 2) {
            EmojiAddCustomDialogUI.F6(kVar.f92635b);
            return;
        }
        if (i16 != 1) {
            EmojiAddCustomDialogUI emojiAddCustomDialogUI = kVar.f92635b;
            int i17 = EmojiAddCustomDialogUI.G;
            emojiAddCustomDialogUI.H6(null);
            return;
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Integer numValueOf = Integer.valueOf(kVar.f92635b.f92295h);
        EmojiAddCustomDialogUI emojiAddCustomDialogUI2 = kVar.f92635b;
        String md52 = emojiAddCustomDialogUI2.f92298n.getMd5();
        EmojiInfo emojiInfo = emojiAddCustomDialogUI2.f92298n;
        String str2 = emojiInfo.field_designerID;
        String str3 = emojiInfo.field_groupId;
        Integer numValueOf2 = Integer.valueOf(emojiAddCustomDialogUI2.f92298n.field_size);
        String str4 = emojiAddCustomDialogUI2.f92296i;
        String str5 = emojiAddCustomDialogUI2.f92298n.field_activityid;
        String str6 = emojiAddCustomDialogUI2.f92297m;
        String strL6 = emojiAddCustomDialogUI2.L6();
        emojiAddCustomDialogUI2.getClass();
        g0Var.c(10431, numValueOf, md52, str2, str3, 1, 1, numValueOf2, str4, str5, str6, strL6, "");
        emojiAddCustomDialogUI2.N6(str);
    }
}
