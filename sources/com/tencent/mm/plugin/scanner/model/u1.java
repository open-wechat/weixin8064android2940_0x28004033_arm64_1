package com.tencent.mm.plugin.scanner.model;

import android.view.View;
import com.tencent.mm.plugin.scanner.ui.BaseScanUI;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class u1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w1 f149711d;

    public u1(w1 w1Var) {
        this.f149711d = w1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/scanner/model/ScanInfoPageViewHelper$buildViewParams$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        y yVar = this.f149711d.f149743a;
        if (yVar != null) {
            ((BaseScanUI) yVar).p7(12);
        }
        l2.m(6, false, -1, 0);
        ie0.a.h(this, "com/tencent/mm/plugin/scanner/model/ScanInfoPageViewHelper$buildViewParams$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
