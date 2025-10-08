package qt2;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.gallery.ui.ImagePreviewUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class l4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f339921d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImagePreviewUI f339922e;

    public l4(ImagePreviewUI imagePreviewUI, int i16) {
        this.f339922e = imagePreviewUI;
        this.f339921d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        RecyclerView recyclerView = this.f339922e.f130177g;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(this.f339921d));
        Collections.reverse(arrayList);
        ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/gallery/ui/ImagePreviewUI$30", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
        recyclerView.b1(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(recyclerView, "com/tencent/mm/plugin/gallery/ui/ImagePreviewUI$30", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
    }
}
