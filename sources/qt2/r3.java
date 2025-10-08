package qt2;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.ui.ImagePreviewUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class r3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImagePreviewUI f340004d;

    public r3(ImagePreviewUI imagePreviewUI) {
        this.f340004d = imagePreviewUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        int dimension = (int) com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.f36677hf);
        ImagePreviewUI imagePreviewUI = this.f340004d;
        imagePreviewUI.f130177g.getLayoutParams().height = (dimension * 2) + (imagePreviewUI.getResources().getDisplayMetrics().widthPixels / 7);
        RecyclerView recyclerView = imagePreviewUI.f130177g;
        int iIntValue = imagePreviewUI.f130184p.intValue();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(iIntValue));
        Collections.reverse(arrayList);
        ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/gallery/ui/ImagePreviewUI$16", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
        recyclerView.b1(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(recyclerView, "com/tencent/mm/plugin/gallery/ui/ImagePreviewUI$16", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
    }
}
