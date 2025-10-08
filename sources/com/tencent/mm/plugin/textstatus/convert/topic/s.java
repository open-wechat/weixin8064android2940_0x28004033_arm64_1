package com.tencent.mm.plugin.textstatus.convert.topic;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class s implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d f163445d;

    /* renamed from: e */
    public final /* synthetic */ u f163446e;

    public s(d dVar, u uVar) {
        this.f163445d = dVar;
        this.f163446e = uVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/convert/topic/SquareSameTopicFriendItemConvert$onBindViewHolder$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d dVar = this.f163445d;
        b64.f fVar = (b64.f) dVar.f163360d.f19818d.f341982b.get(0);
        String field_IconID = b64.c.b(fVar);
        if (fVar.O0()) {
            field_IconID = fVar.field_IconID;
            kotlin.jvm.internal.o.f(field_IconID, "field_IconID");
        }
        di5.l lVar = this.f163446e.f163451e;
        if (lVar == null) {
            kotlin.jvm.internal.o.o("clickArrowListener");
            throw null;
        }
        lVar.invoke(field_IconID);
        b64.f fVar2 = (b64.f) dVar.f163360d.f19818d.f341982b.get(0);
        f64.o oVar = f64.o.f226133a;
        String field_IconID2 = fVar2.field_IconID;
        kotlin.jvm.internal.o.f(field_IconID2, "field_IconID");
        f64.o.h(oVar, 8L, field_IconID2, dVar.f163360d.f19818d.f341982b.size(), null, null, null, 0, 0L, 0L, ja0.i0.x(fVar2, false, 1, null).f219268i, Integer.valueOf(ja0.i0.x(fVar2, false, 1, null).f219275s), null, null, null, 14840, null);
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/convert/topic/SquareSameTopicFriendItemConvert$onBindViewHolder$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
