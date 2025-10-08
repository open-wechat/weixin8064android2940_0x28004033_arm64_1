package qt2;

import android.view.View;
import com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class h1 implements View.OnClickListener {
    public h1(AlbumPreviewUI albumPreviewUI) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/ui/AlbumPreviewUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/gallery/ui/AlbumPreviewUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
