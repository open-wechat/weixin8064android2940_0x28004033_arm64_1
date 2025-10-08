package com.tencent.mm.plugin.appbrand.debugger.console;

import android.text.SpannableStringBuilder;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class r implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ v f73282d;

    public r(v vVar) {
        this.f73282d = vVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/debugger/console/ConsolePrintPanel$3$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.AppBrand.ConsolePrintPanel", "onClick#clearTv", null);
        f0 printer = this.f73282d.getPrinter();
        printer.setText("");
        printer.f73240g.clear();
        printer.f73241h = new SpannableStringBuilder();
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/debugger/console/ConsolePrintPanel$3$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
