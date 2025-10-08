package com.tencent.mm.plugin.emoji.ui.fts;

import android.view.View;
import bv4.n0;
import com.tencent.mm.feature.emoji.b0;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.y1;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.r4;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import nt0.w1;
import sb0.w2;
import tb0.z0;

/* loaded from: classes10.dex */
public class e implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FTSEmojiDetailPageUI f92585d;

    public e(FTSEmojiDetailPageUI fTSEmojiDetailPageUI) {
        this.f92585d = fTSEmojiDetailPageUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/fts/FTSEmojiDetailPageUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FTSEmojiDetailPageUI fTSEmojiDetailPageUI = this.f92585d;
        String md52 = fTSEmojiDetailPageUI.f92571r.getMd5();
        EmojiInfo emojiInfo = fTSEmojiDetailPageUI.f92571r;
        String str = emojiInfo.field_designerID;
        String str2 = emojiInfo.field_thumbUrl;
        String str3 = emojiInfo.field_activityid;
        fTSEmojiDetailPageUI.getClass();
        ((w2) ((z0) n0.c(z0.class))).aa(fTSEmojiDetailPageUI.f92575v, fTSEmojiDetailPageUI.f92576w, fTSEmojiDetailPageUI.f92578y, 1, 0, 0, fTSEmojiDetailPageUI.f92577x);
        ((b0) n0.c(b0.class)).getClass();
        EmojiInfo emojiInfoX1 = r4.f().c().X1(md52);
        String strP = EmojiLogic.p(ru1.m.g(), "", md52);
        if (emojiInfoX1 == null) {
            int i16 = y1.c(strP) ? 2 : 1;
            EmojiInfo emojiInfo2 = new EmojiInfo();
            emojiInfo2.field_md5 = md52;
            emojiInfo2.field_catalog = 65;
            emojiInfo2.field_type = i16;
            emojiInfo2.field_size = (int) w6.l(strP);
            emojiInfo2.field_temp = 1;
            emojiInfo2.field_designerID = str;
            emojiInfo2.field_thumbUrl = str2;
            emojiInfo2.field_activityid = str3;
            ((b0) n0.c(b0.class)).getClass();
            r4.f().c().R0(emojiInfo2);
            emojiInfoX1 = emojiInfo2;
        }
        m2.j("MicroMsg.FTS.FTSEmojiDetailPageUI", "doAddAction %b", Boolean.valueOf(((b0) n0.c(b0.class)).ma().V(fTSEmojiDetailPageUI, emojiInfoX1, 18, w1.s())));
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/fts/FTSEmojiDetailPageUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
