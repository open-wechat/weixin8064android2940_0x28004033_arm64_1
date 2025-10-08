package com.tencent.mm.plugin.textstatus.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class we implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ TextStatusPreviewFinderActivity f164427d;

    public we(TextStatusPreviewFinderActivity textStatusPreviewFinderActivity) {
        this.f164427d = textStatusPreviewFinderActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/TextStatusPreviewFinderActivity$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TextStatusPreviewFinderActivity textStatusPreviewFinderActivity = this.f164427d;
        textStatusPreviewFinderActivity.setResult(-1);
        textStatusPreviewFinderActivity.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/TextStatusPreviewFinderActivity$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
