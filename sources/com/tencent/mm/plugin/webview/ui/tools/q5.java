package com.tencent.mm.plugin.webview.ui.tools;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class q5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z4 f176618d;

    public q5(z4 z4Var) {
        this.f176618d = z4Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/WebViewLongClickHelper$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z4.f177507t = true;
        z4 z4Var = this.f176618d;
        wj4.f fVar = z4Var.f177527o;
        if (fVar != null && fVar.getController() != null) {
            z4Var.f177527o.getController().P0(3);
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var = z4Var.f177518f;
        if (i1Var != null && i1Var.i()) {
            z4Var.f177518f.t();
        }
        com.tencent.mm.plugin.scanner.b0.b(z4Var.l(), z4Var.f177527o.getController().f171880a, z4Var.f177513a, z4Var.f177527o.getWVTopOffset(), new p5(this));
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/WebViewLongClickHelper$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
