package com.tencent.mm.plugin.component.editor;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class d0 implements AdapterView.OnItemSelectedListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorImageUI f91126d;

    public d0(EditorImageUI editorImageUI) {
        this.f91126d = editorImageUI;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/component/editor/EditorImageUI$1", "android/widget/AdapterView$OnItemSelectedListener", "onItemSelected", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        EditorImageUI editorImageUI = this.f91126d;
        if (w6.k(((qp1.c) editorImageUI.f91060h.getItem(i16)).f338708s)) {
            editorImageUI.setMMTitle(String.format("%d/%d", Integer.valueOf(i16 + 1), Integer.valueOf(((ArrayList) editorImageUI.f91057e).size())));
            editorImageUI.enableOptionMenu(true);
        } else {
            editorImageUI.enableOptionMenu(false);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/component/editor/EditorImageUI$1", "android/widget/AdapterView$OnItemSelectedListener", "onItemSelected", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView adapterView) {
    }
}
