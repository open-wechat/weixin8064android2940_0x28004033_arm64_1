package uq0;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ k f374761d;

    /* renamed from: e */
    public final /* synthetic */ d f374762e;

    public j(k kVar, d dVar) {
        this.f374761d = kVar;
        this.f374762e = dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/widgets/MJExportDialog$setCancelClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k kVar = this.f374761d;
        if (!kVar.f374768i) {
            kVar.d(true);
            kVar.f374769m = ((sq0.d) this.f374762e).f357923a.b("click");
            boolean z16 = kVar.f374768i;
            boolean z17 = kVar.f374769m;
        }
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/widgets/MJExportDialog$setCancelClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
