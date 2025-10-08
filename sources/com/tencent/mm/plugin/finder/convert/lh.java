package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class lh implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ji f98273d;

    /* renamed from: e */
    public final /* synthetic */ int f98274e;

    public lh(ji jiVar, int i16) {
        this.f98273d = jiVar;
        this.f98274e = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedPlaceHolderConvert$bindRelJumpTips$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.l lVar = this.f98273d.f98098e;
        if (lVar != null) {
            lVar.invoke(Integer.valueOf(this.f98274e));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedPlaceHolderConvert$bindRelJumpTips$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
