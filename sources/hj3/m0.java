package hj3;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.v64;

/* loaded from: classes12.dex */
public final class m0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorAudioView f262209d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f262210e;

    public m0(EditorAudioView editorAudioView, LinkedList linkedList) {
        this.f262209d = editorAudioView;
        this.f262210e = linkedList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EditorAudioView editorAudioView = this.f262209d;
        editorAudioView.getClass();
        LinkedList audioList = this.f262210e;
        kotlin.jvm.internal.o.g(audioList, "audioList");
        ArrayList arrayList = new ArrayList(editorAudioView.N);
        int i16 = 0;
        for (Object obj : audioList) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            AudioCacheInfo audioCacheInfoC = AudioCacheInfo.f146494J.c((v64) obj, 1);
            audioCacheInfoC.f146504p = 3;
            audioCacheInfoC.f146511w = i16;
            audioCacheInfoC.f146512x = editorAudioView.getMusicRequestId();
            arrayList.add(audioCacheInfoC);
            i16 = i17;
        }
        editorAudioView.I.y(arrayList);
        if (!editorAudioView.V || arrayList.size() <= 0) {
            return;
        }
        RecyclerView recyclerView = editorAudioView.f146728n;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(recyclerView, arrayList2.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView", "addAudioList", "(Ljava/util/List;)V", "Undefined", "scrollToPosition", "(I)V");
        recyclerView.Z0(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(recyclerView, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView", "addAudioList", "(Ljava/util/List;)V", "Undefined", "scrollToPosition", "(I)V");
        editorAudioView.g(0, false);
    }
}
