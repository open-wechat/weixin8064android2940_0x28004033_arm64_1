package com.tencent.mm.plugin.component.editor;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class y0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorUI f91240d;

    public y0(EditorUI editorUI) {
        this.f91240d = editorUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/component/editor/EditorUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        EditorUI editorUI = this.f91240d;
        vp1.j jVar = editorUI.f91081m;
        if (jVar != null) {
            jVar.f385322a.dismiss();
        }
        editorUI.f91080i.setVisibility(8);
        ie0.a.h(this, "com/tencent/mm/plugin/component/editor/EditorUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
