package hj3;

import android.view.View;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioSearchView;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ EditorAudioSearchView f262206d;

    public l(EditorAudioSearchView editorAudioSearchView) {
        this.f262206d = editorAudioSearchView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioSearchView$init$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = EditorAudioSearchView.H;
        this.f262206d.b();
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioSearchView$init$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
