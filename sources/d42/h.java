package d42;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class h implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f208092d;

    public h(l lVar) {
        this.f208092d = lVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/drama/promotion/FinderNativeDramaPromotionContract$ViewCallback$onRefreshError$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l lVar = this.f208092d;
        lVar.y();
        lVar.f103031e.k0();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/drama/promotion/FinderNativeDramaPromotionContract$ViewCallback$onRefreshError$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
