package com.tencent.mm.plugin.scanner.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public final class l3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ScanTranslationResultUI f150245d;

    public l3(ScanTranslationResultUI scanTranslationResultUI) {
        this.f150245d = scanTranslationResultUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/scanner/ui/ScanTranslationResultUI$init$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = ScanTranslationResultUI.H;
        this.f150245d.N6();
        ie0.a.h(this, "com/tencent/mm/plugin/scanner/ui/ScanTranslationResultUI$init$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
