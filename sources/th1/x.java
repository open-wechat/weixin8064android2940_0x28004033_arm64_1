package th1;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class x implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f364556d;

    public x(h0 h0Var) {
        this.f364556d = h0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/uic/RoamBaseContactProviderUIC$ContactAdapter$onCreateViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ft4.f fVarJ3 = this.f364556d.J3();
        if (fVarJ3 != null) {
            fVarJ3.v(new d(e.f364448i, null));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/uic/RoamBaseContactProviderUIC$ContactAdapter$onCreateViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
