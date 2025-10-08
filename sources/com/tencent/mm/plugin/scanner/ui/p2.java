package com.tencent.mm.plugin.scanner.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public class p2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ScanTranslationCaptureUI f150271d;

    public p2(ScanTranslationCaptureUI scanTranslationCaptureUI) {
        this.f150271d = scanTranslationCaptureUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/scanner/ui/ScanTranslationCaptureUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ScanTranslationCaptureUI scanTranslationCaptureUI = this.f150271d;
        scanTranslationCaptureUI.f150006g.n(scanTranslationCaptureUI);
        scanTranslationCaptureUI.P.f56827e = (int) (System.currentTimeMillis() - scanTranslationCaptureUI.Q[0]);
        scanTranslationCaptureUI.P.f56826d = 1L;
        ie0.a.h(this, "com/tencent/mm/plugin/scanner/ui/ScanTranslationCaptureUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
