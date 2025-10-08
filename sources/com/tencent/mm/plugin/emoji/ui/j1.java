package com.tencent.mm.plugin.emoji.ui;

import android.graphics.Rect;
import android.util.Size;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class j1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ EmojiEditorActivity f92622d;

    public j1(EmojiEditorActivity emojiEditorActivity) {
        this.f92622d = emojiEditorActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/EmojiEditorActivity$setupButtons$$inlined$onClicked$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        EmojiEditorActivity emojiEditorActivity = this.f92622d;
        Size size = (Size) ((kotlinx.coroutines.flow.g3) emojiEditorActivity.P6().f386020d).getValue();
        Rect videoClipBounds = emojiEditorActivity.O6().getVideoClipBounds();
        if (videoClipBounds == null) {
            videoClipBounds = new Rect(0, 0, size.getWidth(), size.getHeight());
        }
        emojiEditorActivity.N6(videoClipBounds);
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/EmojiEditorActivity$setupButtons$$inlined$onClicked$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
