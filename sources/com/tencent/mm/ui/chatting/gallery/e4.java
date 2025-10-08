package com.tencent.mm.ui.chatting.gallery;

import android.view.View;
import com.tencent.mm.autogen.events.CancelScanTranslationEvent;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class e4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f188880d;

    public e4(ImageGalleryUI imageGalleryUI) {
        this.f188880d = imageGalleryUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/gallery/ImageGalleryUI$20", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ym3.c cVar = this.f188880d.f188653k3;
        if (cVar != null && !((qn3.l) cVar).c()) {
            this.f188880d.Y6();
        }
        CancelScanTranslationEvent cancelScanTranslationEvent = new CancelScanTranslationEvent();
        dl.s1 s1Var = cancelScanTranslationEvent.f51374g;
        s1Var.f214039a = 1;
        s1Var.f214040b = this.f188880d.B2;
        dl.s1 s1Var2 = cancelScanTranslationEvent.f51374g;
        this.f188880d.o2();
        s1Var2.getClass();
        cancelScanTranslationEvent.e();
        this.f188880d.q7(false);
        this.f188880d.B2 = 0;
        ie0.a.h(this, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI$20", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
