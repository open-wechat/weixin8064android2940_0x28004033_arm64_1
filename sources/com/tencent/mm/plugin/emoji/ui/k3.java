package com.tencent.mm.plugin.emoji.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class k3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ EmoticonCustomCreateResultView f92639d;

    public k3(EmoticonCustomCreateResultView emoticonCustomCreateResultView) {
        this.f92639d = emoticonCustomCreateResultView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/EmoticonCustomCreateResultView$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f92639d.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/EmoticonCustomCreateResultView$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
