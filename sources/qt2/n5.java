package qt2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class n5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ q5 f339957d;

    public n5(q5 q5Var) {
        this.f339957d = q5Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        t5 t5Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/ui/SmartGalleryUI$AlbumInfoAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Object tag = view.getTag();
        if ((tag instanceof ft2.e2) && (t5Var = this.f339957d.f339989f) != null) {
            ((m5) t5Var).a((ft2.e2) tag);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/gallery/ui/SmartGalleryUI$AlbumInfoAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
