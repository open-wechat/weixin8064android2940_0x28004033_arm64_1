package ff2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class h implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i f228673d;

    public h(i iVar) {
        this.f228673d = iVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/member/MemberActionBarUIC$initViews$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i iVar = this.f228673d;
        if (iVar.f228674e == null) {
            z12.g gVarK3 = iVar.K3();
            iVar.f228674e = gVarK3;
            if (gVarK3 != null) {
                gVarK3.n();
            }
        }
        z12.g gVar = iVar.f228674e;
        if (gVar != null) {
            gVar.s();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/member/MemberActionBarUIC$initViews$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
