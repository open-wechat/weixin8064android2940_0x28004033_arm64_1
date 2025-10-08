package qt2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class w5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ a6 f340078d;

    public w5(a6 a6Var) {
        this.f340078d = a6Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        t5 t5Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/ui/SmartGalleryUI$SearchAlbumAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Object tag = view.getTag();
        if ((tag instanceof ft2.e2) && (t5Var = this.f340078d.f339729f) != null) {
            ((m5) t5Var).a((ft2.e2) tag);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/gallery/ui/SmartGalleryUI$SearchAlbumAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
