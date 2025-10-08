package dw1;

import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.service.z4;
import h21.m3;
import java.util.ArrayList;
import wq4.c06;

/* loaded from: classes7.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c06 f216810d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f216811e;

    public k(c06 c06Var, s sVar) {
        this.f216810d = c06Var;
        this.f216811e = sVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/exdevice/uic/SportProfileUIC$updateItemView$16", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z4 z4Var = (z4) n0.c(z4.class);
        c06 c06Var = this.f216810d;
        ((m3) z4Var).ga(c06Var.f396036d, new j(this.f216811e, c06Var));
        ie0.a.h(this, "com/tencent/mm/plugin/exdevice/uic/SportProfileUIC$updateItemView$16", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
