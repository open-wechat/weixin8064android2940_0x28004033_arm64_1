package com.tencent.mm.plugin.scanner.ui;

import android.view.View;
import com.tencent.mm.pluginsdk.ui.tools.g7;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class q2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ScanTranslationCaptureUI f150275d;

    public q2(ScanTranslationCaptureUI scanTranslationCaptureUI) {
        this.f150275d = scanTranslationCaptureUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/scanner/ui/ScanTranslationCaptureUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
        ScanTranslationCaptureUI scanTranslationCaptureUI = this.f150275d;
        ((i70.e) oVar).getClass();
        g7.c(scanTranslationCaptureUI, 561, 1, 0, 1, false, null);
        ie0.a.h(this, "com/tencent/mm/plugin/scanner/ui/ScanTranslationCaptureUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
