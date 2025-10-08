package fv1;

import android.view.View;
import com.tencent.mm.plugin.emojicapture.ui.editor.EditorChangeTextView;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ EditorChangeTextView f233826d;

    public p(EditorChangeTextView editorChangeTextView) {
        this.f233826d = editorChangeTextView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emojicapture/ui/editor/EditorChangeTextView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f233826d.e();
        ie0.a.h(this, "com/tencent/mm/plugin/emojicapture/ui/editor/EditorChangeTextView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
