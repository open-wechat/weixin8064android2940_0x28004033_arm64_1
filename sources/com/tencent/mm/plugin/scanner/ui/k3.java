package com.tencent.mm.plugin.scanner.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class k3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ScanTranslationResultUI f150239d;

    public k3(ScanTranslationResultUI scanTranslationResultUI) {
        this.f150239d = scanTranslationResultUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/scanner/ui/ScanTranslationResultUI$init$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ScanTranslationResultUI.M6(this.f150239d);
        ie0.a.h(this, "com/tencent/mm/plugin/scanner/ui/ScanTranslationResultUI$init$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
