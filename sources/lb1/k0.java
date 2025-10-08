package lb1;

import android.view.View;
import com.tencent.mm.plugin.appbrand.phonenumber.PhoneItem;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class k0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f297197d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ PhoneItem f297198e;

    public k0(l0 l0Var, PhoneItem phoneItem) {
        this.f297197d = l0Var;
        this.f297198e = phoneItem;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/phonenumber/ItemAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l0 l0Var = this.f297197d;
        Iterator it = l0Var.f297215e.iterator();
        while (it.hasNext()) {
            ((PhoneItem) it.next()).f82310o = false;
        }
        this.f297198e.f82310o = true;
        l0Var.notifyDataSetChanged();
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/phonenumber/ItemAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
