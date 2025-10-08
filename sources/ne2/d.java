package ne2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ e f310739d;

    public d(e eVar) {
        this.f310739d = eVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/wish/widget/WishAudiencePanelWidget$GiftItemView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        e eVar = this.f310739d;
        eVar.f310741b.invoke(eVar.f310740a);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/wish/widget/WishAudiencePanelWidget$GiftItemView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
