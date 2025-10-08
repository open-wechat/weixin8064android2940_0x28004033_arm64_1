package com.tencent.mm.plugin.finder.convert;

import java.util.Map;

/* loaded from: classes2.dex */
public final class ns implements tq1.a {

    /* renamed from: a */
    public final /* synthetic */ nj2.b f98431a;

    /* renamed from: b */
    public final /* synthetic */ ps f98432b;

    public ns(nj2.b bVar, ps psVar) {
        this.f98431a = bVar;
        this.f98432b = psVar;
    }

    @Override // tq1.a
    public final Map b(String str) {
        oh5.l lVar = new oh5.l("action_category_id", this.f98431a.f311858d.getString(14));
        oh5.l lVar2 = this.f98432b.f98594f;
        return ph5.c1.j(lVar, new oh5.l("action_category_type", lVar2.f319908e), new oh5.l("bizusername", lVar2.f319907d));
    }
}
