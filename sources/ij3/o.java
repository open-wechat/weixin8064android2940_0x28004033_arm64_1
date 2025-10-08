package ij3;

import android.view.View;
import com.tencent.mm.plugin.recordvideo.ui.editor.audio.EditorAudioSelectFinderVideoView;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class o implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ EditorAudioSelectFinderVideoView f270517d;

    public o(EditorAudioSelectFinderVideoView editorAudioSelectFinderVideoView) {
        this.f270517d = editorAudioSelectFinderVideoView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/ui/editor/audio/EditorAudioSelectFinderVideoView$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.d(view);
        int i16 = EditorAudioSelectFinderVideoView.f146865q;
        this.f270517d.g(view);
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/ui/editor/audio/EditorAudioSelectFinderVideoView$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
