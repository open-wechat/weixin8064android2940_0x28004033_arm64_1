package com.tencent.mm.plugin.emoji.ui;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorClipView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class n1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ EmojiEditorActivity f92651d;

    public n1(EmojiEditorActivity emojiEditorActivity) {
        this.f92651d = emojiEditorActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/EmojiEditorActivity$setupButtons$$inlined$onClicked$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        EmojiEditorActivity emojiEditorActivity = this.f92651d;
        emojiEditorActivity.A.f53226l++;
        emojiEditorActivity.W6(rt1.a.f349411g);
        ViewGroup viewGroup = emojiEditorActivity.f92386s;
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("clipControllerLayout");
            throw null;
        }
        viewGroup.setAlpha(0.0f);
        ViewGroup viewGroup2 = emojiEditorActivity.f92386s;
        if (viewGroup2 == null) {
            kotlin.jvm.internal.o.o("clipControllerLayout");
            throw null;
        }
        viewGroup2.animate().setStartDelay(300L).alpha(1.0f).setDuration(300L).start();
        emojiEditorActivity.O6().setVideoClipBounds(null);
        EmojiEditorClipView emojiEditorClipView = emojiEditorActivity.f92387t;
        if (emojiEditorClipView == null) {
            kotlin.jvm.internal.o.o("clipView");
            throw null;
        }
        Rect rect = emojiEditorClipView.f92078h;
        boolean zIsEmpty = rect.isEmpty();
        Rect rect2 = emojiEditorClipView.f92079i;
        if (zIsEmpty) {
            emojiEditorClipView.c();
            int iMin = Math.min(rect2.width(), rect2.height()) / 2;
            rect.set(rect2.centerX() - iMin, rect2.centerY() - iMin, rect2.centerX() + iMin, rect2.centerY() + iMin);
            emojiEditorClipView.b();
        } else {
            emojiEditorClipView.b();
        }
        emojiEditorClipView.invalidate();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiEditorClipView", "reset, viewport: " + rect + ", surface: " + rect2, null);
        EmojiEditorClipView emojiEditorClipView2 = emojiEditorActivity.f92387t;
        if (emojiEditorClipView2 == null) {
            kotlin.jvm.internal.o.o("clipView");
            throw null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiEditorClipView", "store states", null);
        emojiEditorClipView2.f92081n.set(emojiEditorClipView2.f92079i);
        emojiEditorClipView2.f92080m.set(emojiEditorClipView2.f92078h);
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/EmojiEditorActivity$setupButtons$$inlined$onClicked$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
