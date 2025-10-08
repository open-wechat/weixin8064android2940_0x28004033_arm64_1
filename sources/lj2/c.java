package lj2;

import android.view.View;
import java.util.ArrayList;
import wq4.af4;

/* loaded from: classes7.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ e f298339d;

    /* renamed from: e */
    public final /* synthetic */ af4 f298340e;

    public c(e eVar, af4 af4Var) {
        this.f298339d = eVar;
        this.f298340e = af4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/moreInfo/ProfileMoreInfoVMDrawer$InfoItemDetailAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        e eVar = this.f298339d;
        eVar.f298343d.remove(this.f298340e);
        eVar.f298344e = false;
        eVar.notifyDataSetChanged();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/moreInfo/ProfileMoreInfoVMDrawer$InfoItemDetailAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
