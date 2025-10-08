package com.tencent.mm.pluginsdk.ui.chat;

import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.SuggestEmoiconStruct;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class y8 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ androidx.recyclerview.widget.h3 f180349d;

    /* renamed from: e */
    public final /* synthetic */ z8 f180350e;

    public y8(z8 z8Var, androidx.recyclerview.widget.h3 h3Var) {
        this.f180350e = z8Var;
        this.f180349d = h3Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/chat/SuggestEmoticonBubble$SuggestEmojiAdapter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z8 z8Var = this.f180350e;
        c9 c9Var = z8Var.f180366e;
        c9Var.f();
        c9Var.e("chat_emo_bubble_search", "view_clk", c9Var.c());
        c9 c9Var2 = z8Var.f180366e;
        int adapterPosition = this.f180349d.getAdapterPosition();
        if (TextUtils.isEmpty(c9Var2.f179937i)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.SuggestEmoticonBubble", "Whoops! navToSearch without any input", null);
            c9Var2.f179933e.dismiss();
        } else {
            c9Var2.g(null, 0);
            SuggestEmoiconStruct suggestEmoiconStruct = c9Var2.f179943o;
            suggestEmoiconStruct.f58080g = adapterPosition;
            suggestEmoiconStruct.f58077d = 3L;
            suggestEmoiconStruct.f58092s = System.currentTimeMillis() - c9Var2.f179945q;
            suggestEmoiconStruct.k();
            suggestEmoiconStruct.f58080g = 0L;
            if (c9Var2.f179947s != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.SuggestEmoticonBubble", "Call `onSearchMore`", null);
                c9Var2.f179947s.a(c9Var2.f179937i);
            }
            c9Var2.f179933e.dismiss();
        }
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/chat/SuggestEmoticonBubble$SuggestEmojiAdapter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
