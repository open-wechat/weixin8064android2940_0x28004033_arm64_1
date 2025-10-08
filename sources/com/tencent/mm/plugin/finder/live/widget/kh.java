package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class kh implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ uh f112311d;

    public kh(uh uhVar) {
        this.f112311d = uhVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveFansModifySettingWidget$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        uh uhVar = this.f112311d;
        uhVar.getClass();
        uhVar.postDelayed(new oh(uhVar), 300L);
        di5.a aVar = uhVar.f113308h;
        if (aVar != null) {
            aVar.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansModifySettingWidget$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
