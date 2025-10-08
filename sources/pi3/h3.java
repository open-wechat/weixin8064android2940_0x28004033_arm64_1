package pi3;

import android.view.View;
import com.tencent.mm.plugin.recordvideo.plugin.improve_photo.ImproveRecordEditPhotoPluginLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class h3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveRecordEditPhotoPluginLayout f327594d;

    public h3(ImproveRecordEditPhotoPluginLayout improveRecordEditPhotoPluginLayout) {
        this.f327594d = improveRecordEditPhotoPluginLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View topLayout = this.f327594d.getTopLayout();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(topLayout, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveRecordEditPhotoPluginLayout$loadCurrentPage$2", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        topLayout.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(topLayout, "com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveRecordEditPhotoPluginLayout$loadCurrentPage$2", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }
}
