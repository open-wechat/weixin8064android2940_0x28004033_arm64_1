package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.content.Context;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class f0 extends c75.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f114728a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i0 f114729b;

    public f0(c75.s0 s0Var, i0 i0Var) {
        this.f114728a = s0Var;
        this.f114729b = i0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0185  */
    @Override // c75.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(java.util.Set r27) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 424
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.f0.b(java.util.Set):void");
    }

    @Override // c75.p
    public void c(c75.j item) {
        kotlin.jvm.internal.o.g(item, "item");
        rg2.j jVar = this.f114729b.f114793f;
        int i16 = item.f20385e;
        c75.c cVar = item.f20381a;
        kotlin.jvm.internal.o.e(cVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.RVFeed");
        JSONObject jSONObjectM = jVar.m(null, i16, (sf2.j5) cVar);
        sf2.f1 f1Var = cVar instanceof sf2.f1 ? (sf2.f1) cVar : null;
        if (f1Var != null) {
            f1Var.f355337e = jSONObjectM;
        }
        rg2.i iVar = rg2.i.f345709a;
        Context context = this.f114728a.itemView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        rg2.i.e(iVar, context, item, jSONObjectM, null, 8, null);
    }
}
