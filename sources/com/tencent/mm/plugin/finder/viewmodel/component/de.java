package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class de implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ie f126100d;

    /* renamed from: e */
    public final /* synthetic */ BaseFinderFeed f126101e;

    /* renamed from: f */
    public final /* synthetic */ String f126102f;

    public de(ie ieVar, BaseFinderFeed baseFinderFeed, String str) {
        this.f126100d = ieVar;
        this.f126101e = baseFinderFeed;
        this.f126102f = str;
    }

    @Override // di5.a
    public Object invoke() {
        ie ieVar = this.f126100d;
        ieVar.getClass();
        rj2.e eVar = new rj2.e(1, 65, 5);
        eVar.f346550d = this.f126101e.getItemId();
        eVar.f346561o = this.f126102f;
        eVar.f346560n = 9;
        bv4.m mVarC = bv4.n0.c(w00.e.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        w00.e.Hc((w00.e) mVarC, ieVar.getContext(), eVar, null, 4, null);
        return Boolean.TRUE;
    }
}
