package qt2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class o5 implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ q5 f339961d;

    public o5(q5 q5Var) {
        this.f339961d = q5Var;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/ui/SmartGalleryUI$AlbumInfoAdapter$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        Object tag = view.getTag();
        if (tag instanceof ft2.e2) {
            com.tencent.mm.sdk.platformtools.b0.d(this.f339961d.f339987d, "media info", ((ft2.e2) tag).toString(), null);
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/gallery/ui/SmartGalleryUI$AlbumInfoAdapter$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
