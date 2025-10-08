package com.tencent.mm.plugin.wenote.ui.nativenote;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class n implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NoteEditorUI f178032d;

    public n(NoteEditorUI noteEditorUI) {
        this.f178032d = noteEditorUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wenote/ui/nativenote/NoteEditorUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        NoteEditorUI noteEditorUI = this.f178032d;
        tl4.a0 a0Var = noteEditorUI.f177956t;
        if (a0Var != null) {
            a0Var.f365588a.dismiss();
        }
        noteEditorUI.f177954s.setVisibility(8);
        ie0.a.h(this, "com/tencent/mm/plugin/wenote/ui/nativenote/NoteEditorUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
