package com.tencent.mm.plugin.textstatus.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class ya implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ TextStatusEditVideoPluginLayout f164464d;

    public ya(TextStatusEditVideoPluginLayout textStatusEditVideoPluginLayout) {
        this.f164464d = textStatusEditVideoPluginLayout;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/TextStatusEditVideoPluginLayout$statusChange$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = TextStatusEditVideoPluginLayout.G;
        this.f164464d.getEditFinishPlugin().onClick(view);
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/TextStatusEditVideoPluginLayout$statusChange$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
