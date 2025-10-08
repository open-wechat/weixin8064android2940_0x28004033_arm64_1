package ij3;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView;
import com.tencent.mm.plugin.recordvideo.ui.editor.audio.EditorAudioSelectFinderVideoView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes12.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ EditorAudioSelectFinderVideoView f270513d;

    public k(EditorAudioSelectFinderVideoView editorAudioSelectFinderVideoView) {
        this.f270513d = editorAudioSelectFinderVideoView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/ui/editor/audio/EditorAudioSelectFinderVideoView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        EditorAudioSelectFinderVideoView editorAudioSelectFinderVideoView = this.f270513d;
        q callback = editorAudioSelectFinderVideoView.getCallback();
        if (callback != null) {
            AudioCacheInfo audioCacheInfo = editorAudioSelectFinderVideoView.f146874o;
            com.tencent.mm.plugin.recordvideo.ui.editor.e eVar = (com.tencent.mm.plugin.recordvideo.ui.editor.e) callback;
            if (audioCacheInfo != null) {
                int i16 = EditorAudioView.f146725l1;
                ArrayList arrayList2 = new ArrayList();
                audioCacheInfo.f146503o = 1;
                arrayList2.add(audioCacheInfo);
                EditorAudioView editorAudioView = eVar.f146879a;
                dj3.m mVar = editorAudioView.I;
                mVar.getClass();
                mVar.f211958d.addAll(0, arrayList2);
                mVar.notifyDataSetChanged();
                if (editorAudioView.U) {
                    RecyclerView recyclerView = editorAudioView.f146728n;
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList3.add(0);
                    Collections.reverse(arrayList3);
                    ie0.a.d(recyclerView, arrayList3.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView$initSelectFinderVideoPanel$1", "onFinishSelectFinderVideo", "(Lcom/tencent/mm/plugin/recordvideo/model/audio/AudioCacheInfo;)V", "Undefined", "smoothScrollToPosition", "(I)V");
                    recyclerView.b1(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(recyclerView, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView$initSelectFinderVideoPanel$1", "onFinishSelectFinderVideo", "(Lcom/tencent/mm/plugin/recordvideo/model/audio/AudioCacheInfo;)V", "Undefined", "smoothScrollToPosition", "(I)V");
                    editorAudioView.g(0, false);
                } else {
                    editorAudioView.I.x(0);
                    RecyclerView recyclerView2 = editorAudioView.f146728n;
                    ArrayList arrayList4 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList4.add(0);
                    Collections.reverse(arrayList4);
                    ie0.a.d(recyclerView2, arrayList4.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView$initSelectFinderVideoPanel$1", "onFinishSelectFinderVideo", "(Lcom/tencent/mm/plugin/recordvideo/model/audio/AudioCacheInfo;)V", "Undefined", "smoothScrollToPosition", "(I)V");
                    recyclerView2.b1(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(recyclerView2, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView$initSelectFinderVideoPanel$1", "onFinishSelectFinderVideo", "(Lcom/tencent/mm/plugin/recordvideo/model/audio/AudioCacheInfo;)V", "Undefined", "smoothScrollToPosition", "(I)V");
                }
                editorAudioView.setShowAudioPanel(true);
                EditorAudioView.f(editorAudioView, false);
                editorAudioView.m(true);
                EditorAudioView.a callback2 = editorAudioView.getCallback();
                if (callback2 != null) {
                    callback2.c(audioCacheInfo);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/ui/editor/audio/EditorAudioSelectFinderVideoView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
