package com.tencent.mm.plugin.scanner.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class l1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ScanPassportUI f150243d;

    public l1(ScanPassportUI scanPassportUI) {
        this.f150243d = scanPassportUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/scanner/ui/ScanPassportUI$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = ScanPassportUI.f149997m;
        this.f150243d.K6();
        ie0.a.h(this, "com/tencent/mm/plugin/scanner/ui/ScanPassportUI$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
