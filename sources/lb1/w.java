package lb1;

import android.view.View;
import com.tencent.mm.plugin.appbrand.phonenumber.PhoneItem;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class w implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ x f297292d;

    /* renamed from: e */
    public final /* synthetic */ PhoneItem f297293e;

    public w(x xVar, PhoneItem phoneItem) {
        this.f297292d = xVar;
        this.f297293e = phoneItem;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/phonenumber/DeleteItemAdapter$ViewHolder$fillItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f297292d.f297306d.f297321f.invoke(this.f297293e);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/phonenumber/DeleteItemAdapter$ViewHolder$fillItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
