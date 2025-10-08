package com.tencent.mm.plugin.textstatus.convert.topic;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i f163371d;

    /* renamed from: e */
    public final /* synthetic */ d f163372e;

    public f(i iVar, d dVar) {
        this.f163371d = iVar;
        this.f163372e = dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/convert/topic/SameTopicFriendItemConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.l lVar = this.f163371d.f163390e;
        if (lVar == null) {
            kotlin.jvm.internal.o.o("clickArrowListener");
            throw null;
        }
        d dVar = this.f163372e;
        lVar.invoke(b64.c.b((b64.f) dVar.f163360d.f19818d.f341982b.get(0)));
        b64.f fVar = (b64.f) dVar.f163360d.f19818d.f341982b.get(0);
        f64.o oVar = f64.o.f226133a;
        String field_IconID = fVar.field_IconID;
        kotlin.jvm.internal.o.f(field_IconID, "field_IconID");
        f64.o.h(oVar, 8L, field_IconID, dVar.f163360d.f19818d.f341982b.size(), null, null, null, 0, 0L, 0L, ja0.i0.x(fVar, false, 1, null).f219268i, Integer.valueOf(ja0.i0.x(fVar, false, 1, null).f219275s), null, null, null, 14840, null);
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/convert/topic/SameTopicFriendItemConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
