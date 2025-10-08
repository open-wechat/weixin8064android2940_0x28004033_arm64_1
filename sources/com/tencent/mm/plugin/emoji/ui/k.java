package com.tencent.mm.plugin.emoji.ui;

import com.tencent.mm.storage.emotion.EmojiInfo;
import java.util.List;
import wq4.af0;
import wq4.th6;
import wq4.zf0;

/* loaded from: classes10.dex */
public class k implements a45.b {

    /* renamed from: a */
    public final /* synthetic */ af0 f92634a;

    /* renamed from: b */
    public final /* synthetic */ EmojiAddCustomDialogUI f92635b;

    public k(EmojiAddCustomDialogUI emojiAddCustomDialogUI, af0 af0Var) {
        this.f92635b = emojiAddCustomDialogUI;
        this.f92634a = af0Var;
    }

    @Override // a45.b
    public void a(a45.c cVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiAddCustomDialogUI", "doWhenOK", null);
        EmojiAddCustomDialogUI emojiAddCustomDialogUI = this.f92635b;
        EmojiInfo emojiInfo = emojiAddCustomDialogUI.f92298n;
        boolean z16 = emojiAddCustomDialogUI.f92299o;
        List list = emojiAddCustomDialogUI.f92305u;
        int i16 = emojiAddCustomDialogUI.f92306v;
        th6 th6Var = emojiAddCustomDialogUI.f92307w;
        zf0 zf0Var = emojiAddCustomDialogUI.A;
        List list2 = emojiAddCustomDialogUI.f92310z;
        j jVar = new j(this);
        kotlin.jvm.internal.o.g(emojiInfo, "emojiInfo");
        emojiAddCustomDialogUI.f92300p = new kq.n(emojiInfo, z16, list, i16, th6Var, zf0Var, list2, jVar);
    }

    @Override // a45.b
    public void b() {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.emoji.EmojiAddCustomDialogUI", "doWhenIllegal", null);
        EmojiAddCustomDialogUI emojiAddCustomDialogUI = this.f92635b;
        emojiAddCustomDialogUI.I6();
        EmojiAddCustomDialogUI.F6(emojiAddCustomDialogUI);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Integer numValueOf = Integer.valueOf(emojiAddCustomDialogUI.f92295h);
        String md52 = emojiAddCustomDialogUI.f92298n.getMd5();
        EmojiInfo emojiInfo = emojiAddCustomDialogUI.f92298n;
        g0Var.c(10431, numValueOf, md52, emojiInfo.field_designerID, emojiInfo.field_groupId, 1, 2, Integer.valueOf(emojiAddCustomDialogUI.f92298n.field_size), emojiAddCustomDialogUI.f92296i, emojiAddCustomDialogUI.f92298n.field_activityid, emojiAddCustomDialogUI.f92297m, emojiAddCustomDialogUI.L6(), "");
    }
}
