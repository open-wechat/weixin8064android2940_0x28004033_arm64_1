package com.tencent.mm.plugin.emoji.ui.fts;

import bv4.n0;
import com.tencent.mm.feature.emoji.b0;
import com.tencent.mm.pluginsdk.ui.tools.g7;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.r4;
import com.tencent.mm.vfs.w6;
import j70.o;
import sb0.w2;
import tb0.z0;

/* loaded from: classes10.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSEmojiDetailPageUI f92583d;

    public c(FTSEmojiDetailPageUI fTSEmojiDetailPageUI) {
        this.f92583d = fTSEmojiDetailPageUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        z0 z0Var = (z0) n0.c(z0.class);
        FTSEmojiDetailPageUI fTSEmojiDetailPageUI = this.f92583d;
        ((w2) z0Var).aa(fTSEmojiDetailPageUI.f92575v, fTSEmojiDetailPageUI.f92576w, fTSEmojiDetailPageUI.f92578y, 4, 0, 0, fTSEmojiDetailPageUI.f92577x);
        ((b0) n0.c(b0.class)).getClass();
        EmojiInfo emojiInfoX1 = r4.f().c().X1(fTSEmojiDetailPageUI.f92571r.getMd5());
        if (emojiInfoX1 != null) {
            fTSEmojiDetailPageUI.f92571r = emojiInfoX1;
        }
        if (!rp.a.f().a(fTSEmojiDetailPageUI.f92571r)) {
            if (w6.k(fTSEmojiDetailPageUI.f92573t)) {
                String str = fTSEmojiDetailPageUI.f92573t;
                ((i70.e) ((o) n0.c(o.class))).getClass();
                g7.a(str, fTSEmojiDetailPageUI);
                return;
            }
            return;
        }
        String str2 = fTSEmojiDetailPageUI.f92571r.X0() + "_decode";
        if (w6.k(str2)) {
            w6.h(str2);
        }
        w6.e(str2);
        w6.S(str2, rp.a.f().c(fTSEmojiDetailPageUI.f92571r));
        ((i70.e) ((o) n0.c(o.class))).getClass();
        g7.a(str2, fTSEmojiDetailPageUI);
    }
}
