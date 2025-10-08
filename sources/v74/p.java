package v74;

import android.view.View;
import java.util.ArrayList;
import vj.a9;
import vj.ga;
import vj.ia;

/* loaded from: classes12.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a9 f380065d;

    public p(a9 a9Var) {
        this.f380065d = a9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ting/membership/TingMembershipHelper$showTingBindQQMusicDialog$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a9 a9Var = this.f380065d;
        if (a9Var != null) {
            a9Var.a(new ga(ia.f383107g, null));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/ting/membership/TingMembershipHelper$showTingBindQQMusicDialog$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
