package com.tencent.mm.plugin.emoji.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorClipView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class q1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ EmojiEditorActivity f92680d;

    /* renamed from: e */
    public final /* synthetic */ WeImageView f92681e;

    public q1(EmojiEditorActivity emojiEditorActivity, WeImageView weImageView) {
        this.f92680d = emojiEditorActivity;
        this.f92681e = weImageView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/EmojiEditorActivity$setupButtons$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        EmojiEditorActivity emojiEditorActivity = this.f92680d;
        EmojiEditorClipView emojiEditorClipView = emojiEditorActivity.f92387t;
        if (emojiEditorClipView == null) {
            kotlin.jvm.internal.o.o("clipView");
            throw null;
        }
        if (emojiEditorClipView == null) {
            kotlin.jvm.internal.o.o("clipView");
            throw null;
        }
        emojiEditorClipView.setSquared(!emojiEditorClipView.f92075e);
        EmojiEditorClipView emojiEditorClipView2 = emojiEditorActivity.f92387t;
        if (emojiEditorClipView2 == null) {
            kotlin.jvm.internal.o.o("clipView");
            throw null;
        }
        this.f92681e.setIconColor(emojiEditorClipView2.f92075e ? emojiEditorActivity.getResources().getColor(R.color.aaq) : -1);
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/EmojiEditorActivity$setupButtons$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
