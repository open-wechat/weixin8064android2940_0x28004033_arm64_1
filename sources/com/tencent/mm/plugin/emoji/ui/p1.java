package com.tencent.mm.plugin.emoji.ui;

import android.view.View;
import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorClipView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class p1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ EmojiEditorActivity f92669d;

    /* renamed from: e */
    public final /* synthetic */ WeImageView f92670e;

    public p1(EmojiEditorActivity emojiEditorActivity, WeImageView weImageView) {
        this.f92669d = emojiEditorActivity;
        this.f92670e = weImageView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/EmojiEditorActivity$setupButtons$$inlined$onClicked$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        EmojiEditorClipView emojiEditorClipView = this.f92669d.f92387t;
        if (emojiEditorClipView == null) {
            kotlin.jvm.internal.o.o("clipView");
            throw null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiEditorClipView", "clear states", null);
        emojiEditorClipView.setSquared(false);
        emojiEditorClipView.c();
        emojiEditorClipView.b();
        ut1.m mVar = new ut1.m(emojiEditorClipView);
        ru1.o.a(emojiEditorClipView.f92078h, emojiEditorClipView.f92079i, 300L, mVar);
        this.f92670e.setIconColor(-1);
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/EmojiEditorActivity$setupButtons$$inlined$onClicked$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
