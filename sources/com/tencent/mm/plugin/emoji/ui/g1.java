package com.tencent.mm.plugin.emoji.ui;

import android.view.View;
import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorTextDecorationsContainer;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class g1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ EmojiEditorActivity f92599d;

    public g1(EmojiEditorActivity emojiEditorActivity) {
        this.f92599d = emojiEditorActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/EmojiEditorActivity$setupButtons$$inlined$onClicked$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        rt1.a aVar = rt1.a.f349412h;
        int i16 = EmojiEditorActivity.C;
        EmojiEditorActivity emojiEditorActivity = this.f92599d;
        emojiEditorActivity.W6(aVar);
        emojiEditorActivity.A.f53224j++;
        emojiEditorActivity.f92385r.a(null);
        EmojiEditorTextDecorationsContainer emojiEditorTextDecorationsContainer = emojiEditorActivity.f92384q;
        if (emojiEditorTextDecorationsContainer == null) {
            kotlin.jvm.internal.o.o("textDecorationsContainer");
            throw null;
        }
        emojiEditorTextDecorationsContainer.setEnabled(false);
        com.tencent.mm.ui.tools.z3 z3Var = emojiEditorActivity.f92379i;
        if (z3Var == null) {
            kotlin.jvm.internal.o.o("keyboardHeightProvider");
            throw null;
        }
        z3Var.e();
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/EmojiEditorActivity$setupButtons$$inlined$onClicked$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
