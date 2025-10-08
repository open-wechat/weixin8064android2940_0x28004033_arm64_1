package com.tencent.mm.plugin.product.ui;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import tw4.u7;

/* loaded from: classes13.dex */
public class m1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MallProductUI f144512d;

    public m1(MallProductUI mallProductUI) {
        this.f144512d = mallProductUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        of3.c cVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/product/ui/MallProductUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w wVar = this.f144512d.f144458x;
        nf3.j jVar = wVar.f144563g;
        int i16 = jVar.f310903f;
        boolean z16 = (i16 <= 0 || jVar.f310899b == null || i16 > jVar.g() || (cVar = jVar.f310899b.f310949e) == null || cVar.f319326t == null) ? false : true;
        Activity activity = wVar.f144560d;
        if (z16) {
            Intent intent = new Intent(activity, (Class<?>) MallProductSelectSkuUI.class);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(activity, arrayList2.toArray(), "com/tencent/mm/plugin/product/ui/MallProductHelper", "goSelectSku", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activity.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(activity, "com/tencent/mm/plugin/product/ui/MallProductHelper", "goSelectSku", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11008, jVar.j(), jVar.f310899b.f310945a, Integer.valueOf(w.f144559m), 1);
        } else {
            u7.makeText(activity, R.string.grp, 1).show();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/product/ui/MallProductUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
