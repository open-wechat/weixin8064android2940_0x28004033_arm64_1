package mb2;

import android.view.View;
import java.util.ArrayList;
import pb2.o;

/* loaded from: classes3.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f303747d;

    public a(b bVar) {
        this.f303747d = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/milestone/banner/LiveMilestoneBannerWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((o) this.f303747d.f303749b).T3(null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/milestone/banner/LiveMilestoneBannerWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
