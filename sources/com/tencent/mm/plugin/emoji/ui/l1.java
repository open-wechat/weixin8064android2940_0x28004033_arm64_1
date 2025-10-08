package com.tencent.mm.plugin.emoji.ui;

import android.view.View;
import android.widget.Button;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class l1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ EmojiEditorActivity f92642d;

    public l1(EmojiEditorActivity emojiEditorActivity) {
        this.f92642d = emojiEditorActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/EmojiEditorActivity$setupButtons$$inlined$onClicked$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        rt1.a aVar = rt1.a.f349410f;
        int i16 = EmojiEditorActivity.C;
        EmojiEditorActivity emojiEditorActivity = this.f92642d;
        emojiEditorActivity.W6(aVar);
        ((Button) emojiEditorActivity.findViewById(R.id.ojn)).setText(emojiEditorActivity.getString(R.string.v5));
        emojiEditorActivity.f92390w = true;
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/EmojiEditorActivity$setupButtons$$inlined$onClicked$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
