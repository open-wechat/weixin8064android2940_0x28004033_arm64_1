package com.tencent.mm.plugin.emoji.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class d0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiCustomUI f92524d;

    public d0(EmojiCustomUI emojiCustomUI) {
        this.f92524d = emojiCustomUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/EmojiCustomUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        EmojiCustomUI emojiCustomUI = this.f92524d;
        if (emojiCustomUI.f92330s.ordinal() == 0) {
            tw4.e1.z(emojiCustomUI.getContext(), emojiCustomUI.getResources().getString(R.string.c08), "", emojiCustomUI.getResources().getString(R.string.c06), emojiCustomUI.getResources().getString(R.string.f46319sg), new b0(emojiCustomUI), null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
