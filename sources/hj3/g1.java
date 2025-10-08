package hj3;

import android.view.View;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorPanelHolder;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class g1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ EditorPanelHolder f262178d;

    public g1(EditorPanelHolder editorPanelHolder) {
        this.f262178d = editorPanelHolder;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/ui/editor/EditorPanelHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        EditorPanelHolder editorPanelHolder = this.f262178d;
        if (editorPanelHolder.getCloseTouchOutside()) {
            editorPanelHolder.setShow(false);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorPanelHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
