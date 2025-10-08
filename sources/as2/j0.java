package as2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.forcenotify.ui.ForceNotifyShowUI;
import java.util.ArrayList;
import nt0.kc;

/* loaded from: classes7.dex */
public final class j0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ yr2.c f8947d;

    /* renamed from: e */
    public final /* synthetic */ ForceNotifyShowUI f8948e;

    public j0(yr2.c cVar, ForceNotifyShowUI forceNotifyShowUI) {
        this.f8947d = cVar;
        this.f8948e = forceNotifyShowUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/forcenotify/ui/ForceNotifyShowUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        yr2.c cVar = this.f8947d;
        if (cVar instanceof yr2.p) {
            StringBuilder sb6 = new StringBuilder();
            long j16 = 1000;
            sb6.append(((yr2.p) cVar).f438987n / j16);
            sb6.append(((yr2.p) cVar).f438984h);
            ((xr2.c0) ((e10.q) bv4.n0.c(e10.q.class))).da(cVar.f438946d, sb6.toString(), 2, kc.c() / j16);
        }
        ForceNotifyShowUI forceNotifyShowUI = this.f8948e;
        forceNotifyShowUI.finish();
        forceNotifyShowUI.f129154q = false;
        forceNotifyShowUI.f129155r = false;
        forceNotifyShowUI.overridePendingTransition(0, R.anim.dd);
        ie0.a.h(this, "com/tencent/mm/plugin/forcenotify/ui/ForceNotifyShowUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
