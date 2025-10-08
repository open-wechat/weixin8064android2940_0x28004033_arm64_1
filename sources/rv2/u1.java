package rv2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class u1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ a2 f349978d;

    public u1(a2 a2Var) {
        this.f349978d = a2Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/media/GamePublishGalleryView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f349978d.d();
        ie0.a.h(this, "com/tencent/mm/plugin/game/media/GamePublishGalleryView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
