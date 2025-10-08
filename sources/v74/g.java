package v74;

import android.view.View;
import java.util.ArrayList;
import vj.a9;

/* loaded from: classes12.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a9 f380046d;

    public g(a9 a9Var) {
        this.f380046d = a9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ting/membership/TingMembershipHelper$joinMembershipByBindQQMusicVIP$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z.a(this.f380046d);
        ie0.a.h(this, "com/tencent/mm/plugin/ting/membership/TingMembershipHelper$joinMembershipByBindQQMusicVIP$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
