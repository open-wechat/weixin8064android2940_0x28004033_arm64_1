package com.tencent.mm.plugin.component.editor;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class m implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ EditorFileUI f91172d;

    public m(EditorFileUI editorFileUI) {
        this.f91172d = editorFileUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/component/editor/EditorFileUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean zB = eo.i.b();
        EditorFileUI editorFileUI = this.f91172d;
        if (!zB) {
            tw4.e1.i(editorFileUI.getContext(), R.string.cbp, R.string.yv);
            ie0.a.h(this, "com/tencent/mm/plugin/component/editor/EditorFileUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        f.f91130d.c(new c(editorFileUI.f91049t, false, a.TYPE_FILE, -1));
        editorFileUI.f91039g.setVisibility(8);
        editorFileUI.f91037e.setVisibility(8);
        editorFileUI.f91038f.setVisibility(8);
        editorFileUI.f91042m.setVisibility(8);
        View view2 = editorFileUI.f91045p;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/component/editor/EditorFileUI", "initDownloadingStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/component/editor/EditorFileUI", "initDownloadingStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ie0.a.h(this, "com/tencent/mm/plugin/component/editor/EditorFileUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
