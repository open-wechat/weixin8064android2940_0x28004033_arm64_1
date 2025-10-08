package com.tencent.mm.pluginsdk.ui.chat;

import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.SuggestEmoiconStruct;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class a9 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b9 f179884d;

    public a9(b9 b9Var, c9 c9Var) {
        this.f179884d = b9Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/chat/SuggestEmoticonBubble$ViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b9 b9Var = this.f179884d;
        c9 c9Var = b9Var.f179911f;
        int adapterPosition = b9Var.getAdapterPosition();
        eq.p pVar = b9Var.f179910e;
        c9Var.f();
        HashMap mapC = c9Var.c();
        c9Var.b(mapC, pVar, adapterPosition);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        mapC.put("click_time", Long.valueOf(System.currentTimeMillis()));
        c9Var.e("chat_emo_bubble", "view_clk", mapC);
        w8 w8Var = b9Var.f179911f.A;
        int adapterPosition2 = b9Var.getAdapterPosition();
        eq.p pVar2 = b9Var.f179910e;
        c9 c9Var2 = ((s8) w8Var).f180222a;
        if (pVar2 != null && c9Var2.f179935g != null && c9Var2.f179936h != null) {
            uu4.l lVarC = com.tencent.mm.storage.r4.f().c();
            EmojiInfo emojiInfo = pVar2.f223064a;
            if (lVarC.X1(emojiInfo.field_md5) == null) {
                com.tencent.mm.storage.r4.f().c().insert(emojiInfo);
            }
            c9Var2.f179935g.b(emojiInfo);
            c9Var2.f179936h.clear();
            c9Var2.g(Collections.singletonList(pVar2), 0);
            SuggestEmoiconStruct suggestEmoiconStruct = c9Var2.f179943o;
            suggestEmoiconStruct.f58080g = adapterPosition2;
            suggestEmoiconStruct.f58077d = 1L;
            suggestEmoiconStruct.f58092s = System.currentTimeMillis() - c9Var2.f179945q;
            suggestEmoiconStruct.k();
            suggestEmoiconStruct.f58080g = 0L;
        }
        c9Var2.f179933e.dismiss();
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/chat/SuggestEmoticonBubble$ViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
