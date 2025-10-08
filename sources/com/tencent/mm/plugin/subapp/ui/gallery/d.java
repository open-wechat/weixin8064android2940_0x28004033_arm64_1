package com.tencent.mm.plugin.subapp.ui.gallery;

import android.view.View;
import com.tencent.mm.autogen.events.CancelScanTranslationEvent;
import dl.s1;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ j f162477d;

    public d(j jVar) {
        this.f162477d = jVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryTransAndOcrLogic$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        h hVar = this.f162477d.f162488g;
        if (hVar != null) {
            ((GestureGalleryUI) hVar).n7();
        }
        this.f162477d.a();
        i iVar = this.f162477d.f162486e;
        if (iVar != null) {
            String str = ((GestureGalleryUI) iVar).f162291h;
        }
        CancelScanTranslationEvent cancelScanTranslationEvent = new CancelScanTranslationEvent();
        s1 s1Var = cancelScanTranslationEvent.f51374g;
        j jVar = this.f162477d;
        s1Var.f214039a = jVar.f162493l ? 6 : 5;
        s1Var.f214040b = jVar.f162484c;
        cancelScanTranslationEvent.f51374g.getClass();
        cancelScanTranslationEvent.e();
        this.f162477d.e();
        this.f162477d.f162484c = 0;
        ie0.a.h(this, "com/tencent/mm/plugin/subapp/ui/gallery/GestureGalleryTransAndOcrLogic$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
