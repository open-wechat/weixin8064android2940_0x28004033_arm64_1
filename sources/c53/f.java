package c53;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ l f19664d;

    public f(l lVar) {
        this.f19664d = lVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/media/video/VideoOperationLayer$attach$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l43.o oVar = (l43.o) this.f19664d.f(l43.o.class);
        if (oVar != null) {
            oVar.i();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/media/video/VideoOperationLayer$attach$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
