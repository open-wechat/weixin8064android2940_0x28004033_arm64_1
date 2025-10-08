package com.tencent.mm.plugin.emoji.ui;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.feature.emoji.api.s5;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class l3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ EmoticonCustomCreateResultView f92644d;

    public l3(EmoticonCustomCreateResultView emoticonCustomCreateResultView) {
        this.f92644d = emoticonCustomCreateResultView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/EmoticonCustomCreateResultView$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        EmoticonCustomCreateResultView emoticonCustomCreateResultView = this.f92644d;
        if (emoticonCustomCreateResultView.f92469p == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmoticonCustomCreateResultView", "failed to send emojiInfo since it's null", null);
        } else {
            new bx4.a().o(emoticonCustomCreateResultView.f92461e);
            s5 s5Var = (s5) bv4.n0.c(s5.class);
            AppCompatActivity context = emoticonCustomCreateResultView.getContext();
            EmojiInfo emojiInfo = emoticonCustomCreateResultView.f92469p;
            ((com.tencent.mm.feature.emoji.b0) s5Var).Ma(context, emojiInfo != null ? emojiInfo.getMd5() : null, emoticonCustomCreateResultView.f92469p);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/EmoticonCustomCreateResultView$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
