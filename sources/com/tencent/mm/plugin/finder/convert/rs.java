package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class rs implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ us f98785d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f98786e;

    /* renamed from: f */
    public final /* synthetic */ nj2.c f98787f;

    public rs(us usVar, c75.s0 s0Var, nj2.c cVar) {
        this.f98785d = usVar;
        this.f98786e = s0Var;
        this.f98787f = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderProfileTingAudioPatchItemConvert$addToListenLaterLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View itemView = this.f98786e.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        us.o(this.f98785d, itemView, this.f98787f);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderProfileTingAudioPatchItemConvert$addToListenLaterLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
