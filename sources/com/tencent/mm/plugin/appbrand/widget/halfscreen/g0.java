package com.tencent.mm.plugin.appbrand.widget.halfscreen;

import android.view.View;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.page.h7;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class g0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k6 f85915d;

    public g0(k6 k6Var) {
        this.f85915d = k6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/halfscreen/HalfScreenManger$trySetupHalfScreenCapsuleBar$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        h7 h7VarG2 = this.f85915d.g2();
        if (h7VarG2 != null) {
            h7VarG2.q2(false);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/halfscreen/HalfScreenManger$trySetupHalfScreenCapsuleBar$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
