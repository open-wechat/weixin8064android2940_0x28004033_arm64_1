package ff2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i f228672d;

    public g(i iVar) {
        this.f228672d = iVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/member/MemberActionBarUIC$initViews$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i iVar = this.f228672d;
        if (!iVar.getActivity().isFinishing()) {
            iVar.getActivity().finish();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/member/MemberActionBarUIC$initViews$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
