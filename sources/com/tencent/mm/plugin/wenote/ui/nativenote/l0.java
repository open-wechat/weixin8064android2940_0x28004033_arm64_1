package com.tencent.mm.plugin.wenote.ui.nativenote;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class l0 implements View.OnClickListener {
    public l0(NoteEditorUI noteEditorUI) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wenote/ui/nativenote/NoteEditorUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        NoteEditorUI.W6();
        ie0.a.h(this, "com/tencent/mm/plugin/wenote/ui/nativenote/NoteEditorUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
