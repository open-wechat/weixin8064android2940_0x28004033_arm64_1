package wb4;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import oh5.n;
import ui3.y;
import ui3.z;

/* loaded from: classes12.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ j f390382d;

    public b(j jVar) {
        this.f390382d = jVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/plugin/read/EditReadPlugin$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j jVar = this.f390382d;
        jVar.f390401h = -1;
        jVar.f390402i = false;
        ((ViewGroup) ((n) jVar.f390404n).getValue()).setVisibility(4);
        jVar.f390399f.setVisibility(8);
        y yVar = y.f373252v2;
        z zVar = jVar.f289929d;
        z.p(zVar, yVar, null, 2, null);
        z.p(zVar, y.f373228n2, null, 2, null);
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/plugin/read/EditReadPlugin$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
