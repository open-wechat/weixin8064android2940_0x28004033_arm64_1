package com.tencent.mm.plugin.emoji.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class i1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiEditorActivity f92613d;

    public i1(EmojiEditorActivity emojiEditorActivity) {
        this.f92613d = emojiEditorActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/EmojiEditorActivity$setupButtons$$inlined$onClicked$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        EmojiEditorActivity emojiEditorActivity = this.f92613d;
        emojiEditorActivity.setResult(0);
        emojiEditorActivity.f92392y = 2L;
        emojiEditorActivity.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/EmojiEditorActivity$setupButtons$$inlined$onClicked$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
