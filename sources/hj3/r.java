package hj3;

import android.view.View;
import android.widget.EditText;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioSearchView;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class r implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ EditorAudioSearchView f262232d;

    public r(EditorAudioSearchView editorAudioSearchView) {
        this.f262232d = editorAudioSearchView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioSearchView$init$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        EditText editText = this.f262232d.f146712n;
        if (editText != null) {
            editText.clearFocus();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioSearchView$init$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
