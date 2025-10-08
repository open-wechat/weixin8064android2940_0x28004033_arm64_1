package lc4;

import android.view.View;
import com.tencent.mm.plugin.vlog.ui.video.improve.ImproveEditorVideoCompositionPluginLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveEditorVideoCompositionPluginLayout f297472d;

    public f(ImproveEditorVideoCompositionPluginLayout improveEditorVideoCompositionPluginLayout) {
        this.f297472d = improveEditorVideoCompositionPluginLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View funcBottomParent = this.f297472d.getFuncBottomParent();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(funcBottomParent, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/video/improve/ImproveEditorVideoCompositionPluginLayout$loadCurrentPage$1", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        funcBottomParent.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(funcBottomParent, "com/tencent/mm/plugin/vlog/ui/video/improve/ImproveEditorVideoCompositionPluginLayout$loadCurrentPage$1", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }
}
