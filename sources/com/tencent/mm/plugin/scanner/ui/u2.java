package com.tencent.mm.plugin.scanner.ui;

import android.graphics.Bitmap;
import android.view.View;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public class u2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ScanTranslationCaptureUI f150313d;

    public u2(ScanTranslationCaptureUI scanTranslationCaptureUI) {
        this.f150313d = scanTranslationCaptureUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/scanner/ui/ScanTranslationCaptureUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ScanTranslationCaptureUI scanTranslationCaptureUI = this.f150313d;
        int i16 = scanTranslationCaptureUI.I;
        if (i16 == 2) {
            try {
                scanTranslationCaptureUI.P.f56834l = 1L;
                ((m70.g) ((n70.b0) bv4.n0.c(n70.b0.class))).aa(scanTranslationCaptureUI, scanTranslationCaptureUI.f150020x, new s2(this));
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScanTranslationCaptureUI", e16, "copy to gallery error", new Object[0]);
            }
        } else if (i16 == 3) {
            try {
                scanTranslationCaptureUI.P.f56833k = 1L;
                if (scanTranslationCaptureUI.M == 0) {
                    try {
                        scanTranslationCaptureUI.f150021y = ((com.tencent.mm.plugin.scanner.p0) bv4.n0.c(com.tencent.mm.plugin.scanner.p0.class)).Ca("jpg");
                        com.tencent.mm.sdk.platformtools.x.z0(scanTranslationCaptureUI.f150019w, 80, Bitmap.CompressFormat.JPEG, scanTranslationCaptureUI.f150021y, false);
                    } catch (IOException e17) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScanTranslationCaptureUI", e17, "save translate result file error", new Object[0]);
                    }
                }
                ((m70.g) ((n70.b0) bv4.n0.c(n70.b0.class))).aa(scanTranslationCaptureUI, scanTranslationCaptureUI.f150021y, new t2(this));
            } catch (Exception e18) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScanTranslationCaptureUI", e18, "save to gallery error", new Object[0]);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/scanner/ui/ScanTranslationCaptureUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
