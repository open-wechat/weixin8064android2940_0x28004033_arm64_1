package com.tencent.mm.plugin.appbrand.widget.input;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class b0 implements View.OnKeyListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f86101d;

    public b0(p0 p0Var) {
        this.f86101d = p0Var;
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i16, KeyEvent keyEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(keyEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/input/AppBrandInputInvokeHandler$18", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z", this, array);
        boolean z16 = 67 == i16;
        p0 p0Var = this.f86101d;
        p0Var.f86350z = z16;
        if (z16) {
            p0Var.B.removeCallbacks(p0Var.A);
            p0Var.B.postDelayed(p0Var.A, 1000L);
        } else {
            ((h0) p0Var.A).run();
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/appbrand/widget/input/AppBrandInputInvokeHandler$18", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
        return false;
    }
}
