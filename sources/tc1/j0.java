package tc1;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class j0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ k0 f363517d;

    public j0(k0 k0Var) {
        this.f363517d = k0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/ui/privacy/revoke/UserInfoManageAreaAdapter$updateManageBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f363517d.f363519d.O().A3();
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/ui/privacy/revoke/UserInfoManageAreaAdapter$updateManageBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
