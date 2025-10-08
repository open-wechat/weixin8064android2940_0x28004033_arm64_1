package k82;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class v implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f287244d;

    public v(w wVar) {
        this.f287244d = wVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/gift/widget/GiftPkSelectPanelAnchorListWidget$refreshView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f287244d.a();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/gift/widget/GiftPkSelectPanelAnchorListWidget$refreshView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
