package ui3;

import android.view.View;
import com.tencent.mm.plugin.recordvideo.plugin.parent.RecordEditPhotoPluginLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class h1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecordEditPhotoPluginLayout f373123d;

    public h1(RecordEditPhotoPluginLayout recordEditPhotoPluginLayout) {
        this.f373123d = recordEditPhotoPluginLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View funcBottomParent = this.f373123d.getFuncBottomParent();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(funcBottomParent, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/parent/RecordEditPhotoPluginLayout$loadCurrentPage$1", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        funcBottomParent.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(funcBottomParent, "com/tencent/mm/plugin/recordvideo/plugin/parent/RecordEditPhotoPluginLayout$loadCurrentPage$1", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }
}
