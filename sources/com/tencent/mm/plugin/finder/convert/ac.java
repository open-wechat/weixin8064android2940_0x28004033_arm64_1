package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import com.tencent.mm.plugin.finder.storage.a20;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class ac implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ od f97364d;

    public ac(od odVar) {
        this.f97364d = odVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshPostProgress$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Jg(this.f97364d.f98484f.getF115726d(), a20.f118939a.b0() ? ".ui.FinderHomeAffinityUI" : ".ui.FinderHomeUI");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshPostProgress$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
