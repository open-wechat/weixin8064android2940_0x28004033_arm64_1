package com.tencent.mm.plugin.scanner.ui;

import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.GalleryTranslateReportStruct;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class a4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ TranslationResultUI f150173d;

    public a4(TranslationResultUI translationResultUI) {
        this.f150173d = translationResultUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/scanner/ui/TranslationResultUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        GalleryTranslateReportStruct galleryTranslateReportStruct = new GalleryTranslateReportStruct();
        galleryTranslateReportStruct.f55481e = 7L;
        TranslationResultUI translationResultUI = this.f150173d;
        galleryTranslateReportStruct.f55482f = translationResultUI.f150141h;
        galleryTranslateReportStruct.q(translationResultUI.f150142i);
        galleryTranslateReportStruct.p(translationResultUI.f150143m);
        galleryTranslateReportStruct.k();
        String str = translationResultUI.f150144n.field_resultFile;
        translationResultUI.getClass();
        ((m70.g) ((n70.b0) bv4.n0.c(n70.b0.class))).aa(translationResultUI, str, new e4(translationResultUI));
        ie0.a.h(this, "com/tencent/mm/plugin/scanner/ui/TranslationResultUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
