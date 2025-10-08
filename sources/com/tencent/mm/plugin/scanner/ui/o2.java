package com.tencent.mm.plugin.scanner.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public class o2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ScanTranslationCaptureUI f150267d;

    public o2(ScanTranslationCaptureUI scanTranslationCaptureUI) {
        this.f150267d = scanTranslationCaptureUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/scanner/ui/ScanTranslationCaptureUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = ScanTranslationCaptureUI.T;
        this.f150267d.N6();
        ie0.a.h(this, "com/tencent/mm/plugin/scanner/ui/ScanTranslationCaptureUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
