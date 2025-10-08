package com.tencent.mm.plugin.component.editor;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class k implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ EditorFileUI f91160d;

    public k(EditorFileUI editorFileUI) {
        this.f91160d = editorFileUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/component/editor/EditorFileUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        EditorFileUI editorFileUI = this.f91160d;
        String strC = pp1.b.c(editorFileUI.f91049t);
        new Intent().setAction("android.intent.action.VIEW");
        if (4 == editorFileUI.K6()) {
            editorFileUI.f91053x = false;
            editorFileUI.O6();
        } else {
            editorFileUI.getClass();
            ((as.a) ((bs.v) bv4.n0.c(bs.v.class))).fa(editorFileUI, strC, editorFileUI.f91049t.K, 5);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/component/editor/EditorFileUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
