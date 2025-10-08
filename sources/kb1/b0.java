package kb1;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class b0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d0 f288042d;

    public b0(d0 d0Var) {
        this.f288042d = d0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/permission/jsauth/WMPFVoipCallInScopeAuthNotifyBottomSheet$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f288042d.dismiss();
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/permission/jsauth/WMPFVoipCallInScopeAuthNotifyBottomSheet$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
