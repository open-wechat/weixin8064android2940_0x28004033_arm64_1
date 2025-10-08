package ko2;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.ui.widget.dialog.v1;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class p0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ u0 f292684d;

    public p0(u0 u0Var) {
        this.f292684d = u0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/notice/PayConcertLiveSecondCheckWidget$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        u0 u0Var = this.f292684d;
        oq4.l.k(u0Var.getContext(), "wallet", ".wecoin.ui.WeCoinRechargeView", intent, true);
        v1 v1Var = u0Var.f292705e;
        if (v1Var != null) {
            v1Var.o();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/notice/PayConcertLiveSecondCheckWidget$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
