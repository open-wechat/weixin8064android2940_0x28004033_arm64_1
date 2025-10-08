package fv1;

import android.view.View;
import com.tencent.mm.plugin.emojicapture.ui.editor.EditorChangeTextView;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class t implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorChangeTextView f233830d;

    public t(EditorChangeTextView editorChangeTextView) {
        this.f233830d = editorChangeTextView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emojicapture/ui/editor/EditorChangeTextView$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        EditorChangeTextView editorChangeTextView = this.f233830d;
        editorChangeTextView.f93173o.requestFocus();
        editorChangeTextView.setImeVisibility(true);
        ie0.a.h(this, "com/tencent/mm/plugin/emojicapture/ui/editor/EditorChangeTextView$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
