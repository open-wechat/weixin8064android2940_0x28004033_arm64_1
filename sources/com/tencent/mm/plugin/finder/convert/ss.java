package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class ss implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ us f98854d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f98855e;

    /* renamed from: f */
    public final /* synthetic */ nj2.c f98856f;

    public ss(us usVar, c75.s0 s0Var, nj2.c cVar) {
        this.f98854d = usVar;
        this.f98855e = s0Var;
        this.f98856f = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderProfileTingAudioPatchItemConvert$addToListenLaterLayout$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View itemView = this.f98855e.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        us.o(this.f98854d, itemView, this.f98856f);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderProfileTingAudioPatchItemConvert$addToListenLaterLayout$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
