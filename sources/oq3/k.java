package oq3;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class k implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ n f321428d;

    public k(n nVar) {
        this.f321428d = nVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sight/decode/ui/SightPopupHelper$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f321428d.d();
        ie0.a.h(this, "com/tencent/mm/plugin/sight/decode/ui/SightPopupHelper$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
