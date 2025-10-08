package com.tencent.mm.plugin.location.ui.impl;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class m0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f136173d;

    public m0(o0 o0Var) {
        this.f136173d = o0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/location/ui/impl/RealTimeLocationUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b13.t0 t0Var = this.f136173d.Z;
        Context context = t0Var.f11056a;
        Resources resources = t0Var.f11058c;
        tw4.e1.z(context, resources.getString(R.string.ggz), "", resources.getString(R.string.f46359tl), resources.getString(R.string.f46319sg), new b13.p0(t0Var), new b13.q0(t0Var));
        ie0.a.h(this, "com/tencent/mm/plugin/location/ui/impl/RealTimeLocationUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
