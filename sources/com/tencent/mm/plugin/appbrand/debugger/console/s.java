package com.tencent.mm.plugin.appbrand.debugger.console;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class s implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ v f73286d;

    public s(v vVar) {
        this.f73286d = vVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/debugger/console/ConsolePrintPanel$3$5$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.AppBrand.ConsolePrintPanel", "onClick#hideTv", null);
        this.f73286d.a();
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/debugger/console/ConsolePrintPanel$3$5$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
