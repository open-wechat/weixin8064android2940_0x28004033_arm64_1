package com.tencent.mm.pluginsdk.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class y2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SpeechInputLayout f181639d;

    public y2(SpeechInputLayout speechInputLayout) {
        this.f181639d = speechInputLayout;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        z2 z2Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/SpeechInputLayout$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SpeechInputLayout speechInputLayout = this.f181639d;
        if (speechInputLayout.getCurV2TStatus() >= 2) {
            z2 z2Var2 = speechInputLayout.f179542o;
            if (z2Var2 != null) {
                z2Var2.e(2);
            }
            speechInputLayout.d(1);
        } else if (speechInputLayout.getCurV2TStatus() == 1) {
            speechInputLayout.d(2);
        } else if (speechInputLayout.getCurV2TStatus() == 0 && (z2Var = speechInputLayout.f179542o) != null) {
            z2Var.c(3);
        }
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/SpeechInputLayout$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
