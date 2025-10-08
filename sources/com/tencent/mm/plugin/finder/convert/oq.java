package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class oq implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kj2.b f98515d;

    public oq(kj2.b bVar) {
        this.f98515d = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderProfileAllHeaderConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.a aVar = this.f98515d.f290575m;
        if (aVar != null) {
            aVar.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderProfileAllHeaderConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
