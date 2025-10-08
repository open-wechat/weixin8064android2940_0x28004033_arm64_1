package hj3;

import android.view.View;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class l0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorAudioView f262207d;

    public l0(EditorAudioView editorAudioView) {
        this.f262207d = editorAudioView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f262207d.f146727m;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView$setShowAudioPanel$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView$setShowAudioPanel$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
