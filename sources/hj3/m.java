package hj3;

import android.view.View;
import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioSearchView;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes12.dex */
public final class m implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ EditorAudioSearchView f262208d;

    public m(EditorAudioSearchView editorAudioSearchView) {
        this.f262208d = editorAudioSearchView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioSearchView$init$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        EditorAudioSearchView editorAudioSearchView = this.f262208d;
        dj3.m mVar = editorAudioSearchView.f146719u;
        if (mVar != null) {
            int i16 = editorAudioSearchView.f146722x;
            if (i16 == -1 || i16 >= mVar.getItemCount()) {
                editorAudioSearchView.getCallback();
                editorAudioSearchView.f();
                ii3.u uVar = ii3.v.f270414h;
                ii3.v.f270416j.f58632e = 1L;
                uVar.a();
            } else {
                i callback = editorAudioSearchView.getCallback();
                if (callback != null) {
                    AudioCacheInfo audioCacheInfoV = mVar.v(editorAudioSearchView.f146722x);
                    com.tencent.mm.plugin.recordvideo.ui.editor.d dVar = (com.tencent.mm.plugin.recordvideo.ui.editor.d) callback;
                    if (audioCacheInfoV != null) {
                        ArrayList arrayList2 = new ArrayList();
                        audioCacheInfoV.f146503o = 1;
                        audioCacheInfoV.f146504p = 4;
                        arrayList2.add(audioCacheInfoV);
                        EditorAudioView editorAudioView = dVar.f146878a;
                        dj3.m mVar2 = editorAudioView.I;
                        mVar2.getClass();
                        mVar2.f211958d.addAll(0, arrayList2);
                        mVar2.notifyDataSetChanged();
                        if (editorAudioView.U) {
                            RecyclerView recyclerView = editorAudioView.f146728n;
                            ArrayList arrayList3 = new ArrayList();
                            ThreadLocal threadLocal = je0.c.f279565a;
                            arrayList3.add(0);
                            Collections.reverse(arrayList3);
                            ie0.a.d(recyclerView, arrayList3.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView$initAudioSearchPanel$1", "onSearchAudioFinish", "(Lcom/tencent/mm/plugin/recordvideo/model/audio/AudioCacheInfo;)V", "Undefined", "smoothScrollToPosition", "(I)V");
                            recyclerView.b1(((Integer) arrayList3.get(0)).intValue());
                            ie0.a.f(recyclerView, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView$initAudioSearchPanel$1", "onSearchAudioFinish", "(Lcom/tencent/mm/plugin/recordvideo/model/audio/AudioCacheInfo;)V", "Undefined", "smoothScrollToPosition", "(I)V");
                            editorAudioView.g(0, false);
                        } else {
                            editorAudioView.I.x(0);
                            RecyclerView recyclerView2 = editorAudioView.f146728n;
                            ArrayList arrayList4 = new ArrayList();
                            ThreadLocal threadLocal2 = je0.c.f279565a;
                            arrayList4.add(0);
                            Collections.reverse(arrayList4);
                            ie0.a.d(recyclerView2, arrayList4.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView$initAudioSearchPanel$1", "onSearchAudioFinish", "(Lcom/tencent/mm/plugin/recordvideo/model/audio/AudioCacheInfo;)V", "Undefined", "smoothScrollToPosition", "(I)V");
                            recyclerView2.b1(((Integer) arrayList4.get(0)).intValue());
                            ie0.a.f(recyclerView2, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView$initAudioSearchPanel$1", "onSearchAudioFinish", "(Lcom/tencent/mm/plugin/recordvideo/model/audio/AudioCacheInfo;)V", "Undefined", "smoothScrollToPosition", "(I)V");
                        }
                        editorAudioView.k(false);
                        editorAudioView.setShowAudioPanel(true);
                        editorAudioView.m(true);
                        EditorAudioView.a callback2 = editorAudioView.getCallback();
                        if (callback2 != null) {
                            callback2.c(audioCacheInfoV);
                        }
                    }
                }
                editorAudioSearchView.f();
                ii3.u uVar2 = ii3.v.f270414h;
                ii3.v.f270416j.f58632e = 0L;
                uVar2.a();
            }
            editorAudioSearchView.g();
        }
        EditText editText = editorAudioSearchView.f146712n;
        if (editText != null) {
            editText.clearFocus();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioSearchView$init$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
