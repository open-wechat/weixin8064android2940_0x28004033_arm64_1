package com.tencent.mm.plugin.scanner.ui;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public class r2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ScanTranslationCaptureUI f150280d;

    public r2(ScanTranslationCaptureUI scanTranslationCaptureUI) {
        this.f150280d = scanTranslationCaptureUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/scanner/ui/ScanTranslationCaptureUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ScanTranslationCaptureUI scanTranslationCaptureUI = this.f150280d;
        int i16 = scanTranslationCaptureUI.I;
        if (i16 == 3) {
            Bitmap bitmap = scanTranslationCaptureUI.f150018v;
            if (bitmap != null) {
                scanTranslationCaptureUI.T6(bitmap);
            }
            if (scanTranslationCaptureUI.f150003J.equalsIgnoreCase("zh_CN")) {
                scanTranslationCaptureUI.f150012p.setImageResource(R.raw.translation_result_chinese_highlighted);
            } else {
                scanTranslationCaptureUI.f150012p.setImageResource(R.raw.translation_result_english_highlighted);
            }
            scanTranslationCaptureUI.I = 2;
            scanTranslationCaptureUI.P.f56832j++;
        } else if (i16 == 2) {
            Bitmap bitmap2 = scanTranslationCaptureUI.f150019w;
            if (bitmap2 != null) {
                scanTranslationCaptureUI.T6(bitmap2);
            }
            if (scanTranslationCaptureUI.f150003J.equalsIgnoreCase("zh_CN")) {
                scanTranslationCaptureUI.f150012p.setImageResource(R.drawable.b81);
            } else {
                scanTranslationCaptureUI.f150012p.setImageResource(R.drawable.b83);
            }
            scanTranslationCaptureUI.I = 3;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/scanner/ui/ScanTranslationCaptureUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
