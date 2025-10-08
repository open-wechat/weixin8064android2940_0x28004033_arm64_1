package jh3;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class r implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ y f280057d;

    public r(y yVar) {
        this.f280057d = yVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recharge/ui/form/MobileHistoryAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f280057d.f280071m.dismissDropDown();
        ie0.a.h(this, "com/tencent/mm/plugin/recharge/ui/form/MobileHistoryAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
