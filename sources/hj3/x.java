package hj3;

import android.view.View;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class x implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorAudioView f262258d;

    public x(EditorAudioView editorAudioView) {
        this.f262258d = editorAudioView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f262258d.toggleLyrics(!r7.S);
        yi3.h.f437076a.d(20);
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
