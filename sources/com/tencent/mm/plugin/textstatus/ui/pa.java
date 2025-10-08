package com.tencent.mm.plugin.textstatus.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class pa implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ TextStatusEditPhotoPluginLayout f164244d;

    public pa(TextStatusEditPhotoPluginLayout textStatusEditPhotoPluginLayout) {
        this.f164244d = textStatusEditPhotoPluginLayout;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/TextStatusEditPhotoPluginLayout$loadCurrentPage$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = TextStatusEditPhotoPluginLayout.H;
        this.f164244d.getEditFinishPlugin().onClick(view);
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/TextStatusEditPhotoPluginLayout$loadCurrentPage$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
