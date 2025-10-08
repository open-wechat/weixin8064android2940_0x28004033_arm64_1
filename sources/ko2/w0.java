package ko2;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.ui.widget.dialog.v1;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class w0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b1 f292716d;

    public w0(b1 b1Var) {
        this.f292716d = b1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/notice/PayLiveSecondCheckWidget$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        b1 b1Var = this.f292716d;
        oq4.l.k(b1Var.getContext(), "wallet", ".wecoin.ui.WeCoinRechargeView", intent, true);
        v1 v1Var = b1Var.f292589e;
        if (v1Var != null) {
            v1Var.o();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/notice/PayLiveSecondCheckWidget$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
