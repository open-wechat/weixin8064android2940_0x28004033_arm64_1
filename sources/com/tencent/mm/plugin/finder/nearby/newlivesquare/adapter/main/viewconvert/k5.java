package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.content.Context;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class k5 extends c75.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f114848a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m5 f114849b;

    public k5(c75.s0 s0Var, m5 m5Var) {
        this.f114848a = s0Var;
        this.f114849b = m5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x0254  */
    @Override // c75.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(java.util.Set r29) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 631
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.k5.b(java.util.Set):void");
    }

    @Override // c75.p
    public void c(c75.j item) {
        kotlin.jvm.internal.o.g(item, "item");
        rg2.j jVar = this.f114849b.f114879f;
        int i16 = item.f20385e;
        c75.c cVar = item.f20381a;
        kotlin.jvm.internal.o.e(cVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.RVFeed");
        JSONObject jSONObjectM = jVar.m(null, i16, (sf2.j5) cVar);
        sf2.f1 f1Var = cVar instanceof sf2.f1 ? (sf2.f1) cVar : null;
        if (f1Var != null) {
            f1Var.f355337e = jSONObjectM;
        }
        rg2.i iVar = rg2.i.f345709a;
        Context context = this.f114848a.itemView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        rg2.i.e(iVar, context, item, jSONObjectM, null, 8, null);
    }
}
