package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.content.Context;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class f1 extends c75.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f114730a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l1 f114731b;

    public f1(c75.s0 s0Var, l1 l1Var) {
        this.f114730a = s0Var;
        this.f114731b = l1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x01b7  */
    @Override // c75.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(java.util.Set r28) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 675
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.f1.b(java.util.Set):void");
    }

    @Override // c75.p
    public void c(c75.j item) {
        kotlin.jvm.internal.o.g(item, "item");
        rg2.j jVar = this.f114731b.f114854g;
        int i16 = item.f20385e;
        c75.c cVar = item.f20381a;
        kotlin.jvm.internal.o.e(cVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.RVFeed");
        JSONObject jSONObjectM = jVar.m(null, i16, (sf2.j5) cVar);
        ug2.n nVar = cVar instanceof ug2.n ? (ug2.n) cVar : null;
        if (nVar != null) {
            nVar.f372865e = jSONObjectM;
        }
        ug2.l lVar = cVar instanceof ug2.l ? (ug2.l) cVar : null;
        if (lVar != null) {
            lVar.f372862g = jSONObjectM;
        }
        rg2.i iVar = rg2.i.f345709a;
        Context context = this.f114730a.itemView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        rg2.i.e(iVar, context, item, jSONObjectM, null, 8, null);
    }
}
