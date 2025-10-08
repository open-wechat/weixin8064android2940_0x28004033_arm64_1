package wb4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ j f390381d;

    public a(j jVar) {
        this.f390381d = jVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/plugin/read/EditReadPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j jVar = this.f390381d;
        if (!jVar.f390402i) {
            jVar.z();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/plugin/read/EditReadPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
