package in;

import android.view.View;
import hl.u0;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class j0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ mx4.a f271166d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u0 f271167e;

    public j0(mx4.a aVar, u0 u0Var) {
        this.f271166d = aVar;
        this.f271167e = u0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatting/viewfactory/ContactItemView$updateViewModel$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        mx4.a aVar = this.f271166d;
        aVar.f307684f = !aVar.f307684f;
        u0 u0Var = this.f271167e;
        u0Var.a().setSelected(aVar.f307684f);
        u0Var.a().setChecked(aVar.f307684f);
        di5.l lVar = aVar.f307685g;
        if (lVar != null) {
            lVar.invoke(aVar);
        }
        ie0.a.h(this, "com/tencent/mm/chatting/viewfactory/ContactItemView$updateViewModel$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
