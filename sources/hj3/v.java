package hj3;

import android.content.res.Resources;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes12.dex */
public final class v extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorAudioView f262240d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(EditorAudioView editorAudioView) {
        super(2);
        this.f262240d = editorAudioView;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        int iIntValue = ((Number) obj).intValue();
        AudioCacheInfo info = (AudioCacheInfo) obj2;
        kotlin.jvm.internal.o.g(info, "info");
        EditorAudioView editorAudioView = this.f262240d;
        if (iIntValue != editorAudioView.I.getItemCount() && iIntValue != editorAudioView.f146726J) {
            RecyclerView.LayoutManager layoutManager = editorAudioView.f146728n.getLayoutManager();
            kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int iT = linearLayoutManager.t();
            int iX = linearLayoutManager.x();
            if (info.f146503o == 2) {
                RecyclerView recyclerView = editorAudioView.f146728n;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(iIntValue));
                Collections.reverse(arrayList);
                ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView$2", "invoke", "(ILcom/tencent/mm/plugin/recordvideo/model/audio/AudioCacheInfo;)V", "Undefined", "smoothScrollToPosition", "(I)V");
                recyclerView.b1(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(recyclerView, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView$2", "invoke", "(ILcom/tencent/mm/plugin/recordvideo/model/audio/AudioCacheInfo;)V", "Undefined", "smoothScrollToPosition", "(I)V");
                EditorAudioView.i(editorAudioView, iIntValue, false, 2, null);
            } else {
                if (iT <= iIntValue && iIntValue <= iX) {
                    EditorAudioView.i(editorAudioView, iIntValue, false, 2, null);
                } else {
                    RecyclerView recyclerView2 = editorAudioView.f146728n;
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(Integer.valueOf(iIntValue));
                    Collections.reverse(arrayList2);
                    ie0.a.d(recyclerView2, arrayList2.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView$2", "invoke", "(ILcom/tencent/mm/plugin/recordvideo/model/audio/AudioCacheInfo;)V", "Undefined", "smoothScrollToPosition", "(I)V");
                    recyclerView2.b1(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(recyclerView2, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView$2", "invoke", "(ILcom/tencent/mm/plugin/recordvideo/model/audio/AudioCacheInfo;)V", "Undefined", "smoothScrollToPosition", "(I)V");
                }
            }
        }
        if (iIntValue == editorAudioView.f146726J) {
            editorAudioView.l();
        }
        return oh5.f0.f319900a;
    }
}
