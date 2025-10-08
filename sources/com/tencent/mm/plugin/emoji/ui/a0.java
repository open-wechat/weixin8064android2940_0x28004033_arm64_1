package com.tencent.mm.plugin.emoji.ui;

import android.content.DialogInterface;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.w4;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class a0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiCustomUI f92491d;

    public a0(EmojiCustomUI emojiCustomUI) {
        this.f92491d = emojiCustomUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.q3 q3Var;
        Object[] objArr = new Object[1];
        EmojiCustomUI emojiCustomUI = this.f92491d;
        ArrayList arrayList = emojiCustomUI.f92331t;
        objArr[0] = Integer.valueOf(arrayList == null ? 0 : arrayList.size());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiCustomUI", "deleteEmoji mSelectedList size:%d", objArr);
        ArrayList arrayList2 = emojiCustomUI.f92331t;
        if (arrayList2 == null || arrayList2.size() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.emoji.EmojiCustomUI", "empty seleted list", null);
            return;
        }
        emojiCustomUI.f92328q = tw4.e1.P(emojiCustomUI, emojiCustomUI.getString(R.string.f46545yv), emojiCustomUI.getString(R.string.bvs), true, true, new f0(emojiCustomUI));
        ArrayList arrayList3 = emojiCustomUI.f92331t;
        Object[] objArr2 = new Object[1];
        objArr2[0] = Integer.valueOf(arrayList3 == null ? 0 : arrayList3.size());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiCustomUI", "deleteSyncEmoji list size:%d", objArr2);
        if (arrayList3 == null || arrayList3.size() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiCustomUI", "empty size.", null);
        } else {
            rg0.j1.n().f345592b.g(new du1.g(emojiCustomUI.f92332u, 2, EmojiCustomUI.L6(emojiCustomUI.f92331t), null));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiCustomUI", "touchBatchEmojiBackup over emoji size. need touch :%b", Boolean.FALSE);
        if (w4.s(emojiCustomUI) || (q3Var = emojiCustomUI.S) == null) {
            return;
        }
        q3Var.sendEmptyMessageDelayed(1003, 0);
    }
}
