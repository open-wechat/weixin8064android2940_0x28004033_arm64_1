package com.tencent.mm.plugin.emoji.ui.fts;

import android.view.View;
import bv4.n0;
import com.tencent.mm.feature.emoji.api.s5;
import com.tencent.mm.feature.emoji.b0;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.util.ArrayList;
import sb0.w2;
import tb0.z0;

/* loaded from: classes10.dex */
public class f implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FTSEmojiDetailPageUI f92586d;

    public f(FTSEmojiDetailPageUI fTSEmojiDetailPageUI) {
        this.f92586d = fTSEmojiDetailPageUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/fts/FTSEmojiDetailPageUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = FTSEmojiDetailPageUI.Q;
        FTSEmojiDetailPageUI fTSEmojiDetailPageUI = this.f92586d;
        fTSEmojiDetailPageUI.getClass();
        ((w2) ((z0) n0.c(z0.class))).aa(fTSEmojiDetailPageUI.f92575v, fTSEmojiDetailPageUI.f92576w, fTSEmojiDetailPageUI.f92578y, 2, 0, 0, fTSEmojiDetailPageUI.f92577x);
        EmojiInfo emojiInfo = fTSEmojiDetailPageUI.I == 1 ? fTSEmojiDetailPageUI.f92572s : fTSEmojiDetailPageUI.f92571r;
        ((b0) ((s5) n0.c(s5.class))).Ma(fTSEmojiDetailPageUI, emojiInfo.field_md5, emojiInfo);
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/fts/FTSEmojiDetailPageUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
