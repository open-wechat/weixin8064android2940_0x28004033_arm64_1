package hj3;

import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioSearchView;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ EditorAudioSearchView f262203d;

    public k(EditorAudioSearchView editorAudioSearchView) {
        this.f262203d = editorAudioSearchView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        EditText editText;
        Editable text;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioSearchView$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        EditorAudioSearchView editorAudioSearchView = this.f262203d;
        EditText editText2 = editorAudioSearchView.f146712n;
        boolean z16 = false;
        if (editText2 != null && (text = editText2.getText()) != null) {
            if (!(text.length() == 0)) {
                z16 = true;
            }
        }
        if (z16 && (editText = editorAudioSearchView.f146712n) != null) {
            editText.setText((CharSequence) null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioSearchView$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
