package hj3;

import android.text.Editable;
import android.view.View;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorInputView;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class y0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorInputView f262264d;

    public y0(EditorInputView editorInputView) {
        this.f262264d = editorInputView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/ui/editor/EditorInputView$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        EditorInputView editorInputView = this.f262264d;
        if (!editorInputView.getConfirm().isEnabled() || !editorInputView.getEnableClickOutsideConfirm()) {
            ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorInputView$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (editorInputView.getMode() == 0 || editorInputView.getMode() == 2) {
            Editable text = editorInputView.f146755o.getText();
            a1 textCallback = editorInputView.getTextCallback();
            if (textCallback != null) {
                textCallback.a(text, editorInputView.f146766z, editorInputView.A, editorInputView.C);
            }
            editorInputView.f146755o.clearFocus();
        } else if (editorInputView.getMode() == 1) {
            Editable text2 = editorInputView.f146763w.getText();
            b1 tipCallback = editorInputView.getTipCallback();
            if (tipCallback != null) {
                ((ki3.o) tipCallback).a(text2, -1, 0, editorInputView.C);
            }
            editorInputView.f146763w.clearFocus();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorInputView$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
