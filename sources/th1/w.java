package th1;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class w implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f364549d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f364550e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y f364551f;

    public w(a0 a0Var, h0 h0Var, y yVar) {
        this.f364549d = a0Var;
        this.f364550e = h0Var;
        this.f364551f = yVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/uic/RoamBaseContactProviderUIC$ContactAdapter$onCreateViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int adapterPosition = this.f364549d.getAdapterPosition();
        if (adapterPosition == -1) {
            ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/uic/RoamBaseContactProviderUIC$ContactAdapter$onCreateViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        ft4.f fVarJ3 = this.f364550e.J3();
        if (fVarJ3 == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/uic/RoamBaseContactProviderUIC$ContactAdapter$onCreateViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        fVarJ3.v(new g2(!((b2) fVarJ3.getState()).d(r7.f364565a), (z) this.f364551f.f364559d.get(adapterPosition), null, 4, null));
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/uic/RoamBaseContactProviderUIC$ContactAdapter$onCreateViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
