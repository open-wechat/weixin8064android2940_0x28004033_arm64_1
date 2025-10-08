package dw1;

import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.service.z4;
import h21.m3;
import java.util.ArrayList;
import wq4.c06;

/* loaded from: classes7.dex */
public final class y implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c06 f216848d;

    /* renamed from: e */
    public final /* synthetic */ a0 f216849e;

    public y(c06 c06Var, a0 a0Var) {
        this.f216848d = c06Var;
        this.f216849e = a0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/exdevice/uic/SportRankUIC$handleRankRecordView$1$2$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z4 z4Var = (z4) n0.c(z4.class);
        c06 c06Var = this.f216848d;
        ((m3) z4Var).ga(c06Var.f396036d, new x(this.f216849e, c06Var));
        ie0.a.h(this, "com/tencent/mm/plugin/exdevice/uic/SportRankUIC$handleRankRecordView$1$2$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
