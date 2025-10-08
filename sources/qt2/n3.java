package qt2;

import android.view.View;
import com.tencent.mm.plugin.gallery.ui.ImagePreviewUI;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class n3 implements View.OnClickListener {
    public n3(ImagePreviewUI imagePreviewUI) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/ui/ImagePreviewUI$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/gallery/ui/ImagePreviewUI$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
