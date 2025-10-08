package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class ih implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ji f98016d;

    public ih(ji jiVar) {
        this.f98016d = jiVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedPlaceHolderConvert$bindNormal$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ji jiVar = this.f98016d;
        di5.l lVar = jiVar.f98098e;
        if (lVar != null) {
            lVar.invoke(Integer.valueOf(jiVar.f98111u));
        }
        jiVar.B();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedPlaceHolderConvert$bindNormal$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
