package com.tencent.mm.plugin.component.editor;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class n implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ EditorFileUI f91190d;

    public n(EditorFileUI editorFileUI) {
        this.f91190d = editorFileUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/component/editor/EditorFileUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = EditorFileUI.B;
        EditorFileUI editorFileUI = this.f91190d;
        editorFileUI.N6();
        f.f91130d.e(editorFileUI.f91049t.T);
        ie0.a.h(this, "com/tencent/mm/plugin/component/editor/EditorFileUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
