package com.tencent.mm.plugin.voip.widget;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class l implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ k f167143d;

    public l(k kVar) {
        this.f167143d = kVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/voip/widget/NewVoipSmallWindow$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k kVar = this.f167143d;
        kVar.f167117d.W();
        kVar.c(new l$$a());
        ie0.a.h(this, "com/tencent/mm/plugin/voip/widget/NewVoipSmallWindow$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
