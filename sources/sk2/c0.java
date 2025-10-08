package sk2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class c0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f0 f356947d;

    public c0(f0 f0Var) {
        this.f356947d = f0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/share/FinderShareGuidePopupTipUIC$initContent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f356947d.S3();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/share/FinderShareGuidePopupTipUIC$initContent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
