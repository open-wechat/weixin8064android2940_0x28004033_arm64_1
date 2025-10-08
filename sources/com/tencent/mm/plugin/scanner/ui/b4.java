package com.tencent.mm.plugin.scanner.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class b4 implements com.tencent.mm.ui.tools.i4 {

    /* renamed from: a */
    public final /* synthetic */ TranslationResultUI f150179a;

    public b4(TranslationResultUI translationResultUI) {
        this.f150179a = translationResultUI;
    }

    @Override // com.tencent.mm.ui.tools.i4
    public void a(float f16, float f17) {
        TranslationResultUI translationResultUI = this.f150179a;
        float height = 1.0f - (f17 / translationResultUI.f150147q.getHeight());
        float f18 = height <= 1.0f ? height : 1.0f;
        if (translationResultUI.f150148r != null) {
            if (f16 == 0.0f && f17 == 0.0f) {
                View view = translationResultUI.f150150t;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/scanner/ui/TranslationResultUI$4", "onGalleryScale", "(FF)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/scanner/ui/TranslationResultUI$4", "onGalleryScale", "(FF)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                View view2 = translationResultUI.f150150t;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/scanner/ui/TranslationResultUI$4", "onGalleryScale", "(FF)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/scanner/ui/TranslationResultUI$4", "onGalleryScale", "(FF)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            translationResultUI.f150148r.setPivotX(translationResultUI.f150147q.getWidth() / 2);
            translationResultUI.f150148r.setPivotY(translationResultUI.f150147q.getHeight() / 2);
            translationResultUI.f150148r.setScaleX(f18);
            translationResultUI.f150148r.setScaleY(f18);
            translationResultUI.f150148r.setTranslationX(f16);
            translationResultUI.f150148r.setTranslationY(f17);
            View view3 = translationResultUI.f150151u;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(Float.valueOf(f18));
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/scanner/ui/TranslationResultUI$4", "onGalleryScale", "(FF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view3.setAlpha(((Float) arrayList3.get(0)).floatValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/scanner/ui/TranslationResultUI$4", "onGalleryScale", "(FF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
    }

    @Override // com.tencent.mm.ui.tools.i4
    public void b(float f16, float f17) {
    }
}
