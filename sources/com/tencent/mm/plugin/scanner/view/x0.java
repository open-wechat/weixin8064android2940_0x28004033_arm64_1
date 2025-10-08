package com.tencent.mm.plugin.scanner.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class x0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ScanTranslationMaskView f150642d;

    public x0(ScanTranslationMaskView scanTranslationMaskView) {
        this.f150642d = scanTranslationMaskView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/scanner/view/ScanTranslationMaskView$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ScanTranslationMaskView scanTranslationMaskView = this.f150642d;
        dn3.a scanCamera = scanTranslationMaskView.getScanCamera();
        if (scanCamera != null) {
            scanCamera.n(scanTranslationMaskView);
        }
        scanTranslationMaskView.f150552z = (int) (System.currentTimeMillis() - scanTranslationMaskView.f150551y[0]);
        ie0.a.h(this, "com/tencent/mm/plugin/scanner/view/ScanTranslationMaskView$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
