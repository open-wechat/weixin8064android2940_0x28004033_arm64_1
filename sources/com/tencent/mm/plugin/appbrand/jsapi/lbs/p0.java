package com.tencent.mm.plugin.appbrand.jsapi.lbs;

import android.view.View;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class p0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f76660d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r0 f76661e;

    public p0(r0 r0Var, i1 i1Var) {
        this.f76661e = r0Var;
        this.f76660d = i1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/jsapi/lbs/JsApiOpenMapApp$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f76660d.t();
        this.f76661e.f76673s = false;
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/jsapi/lbs/JsApiOpenMapApp$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
