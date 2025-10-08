package com.tencent.mm.plugin.scanner.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class j3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ScanTranslationResultUI f150235d;

    public j3(ScanTranslationResultUI scanTranslationResultUI) {
        this.f150235d = scanTranslationResultUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/scanner/ui/ScanTranslationResultUI$init$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ScanTranslationResultUI.K6(this.f150235d);
        ie0.a.h(this, "com/tencent/mm/plugin/scanner/ui/ScanTranslationResultUI$init$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
