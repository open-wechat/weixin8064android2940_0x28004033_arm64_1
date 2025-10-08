package ki3;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class w implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ z f290300d;

    public w(z zVar) {
        this.f290300d = zVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/EditItemContainerPlugin$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ui3.z.p(this.f290300d.f290330e, ui3.y.R, null, 2, null);
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/EditItemContainerPlugin$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
