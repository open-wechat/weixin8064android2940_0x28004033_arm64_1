package hj3;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class w implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorAudioView f262256d;

    public w(EditorAudioView editorAudioView) {
        this.f262256d = editorAudioView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f262256d.l();
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
