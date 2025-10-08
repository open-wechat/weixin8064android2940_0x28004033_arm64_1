package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class l9 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s9 f107291d;

    public l9(s9 s9Var) {
        this.f107291d = s9Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        l92.c cVar = (l92.c) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiveCoreAnchor", "micCoverDataChangeEvent: " + cVar.f296817a, null);
        ah0.v.V(new k9(this.f107291d, cVar));
    }
}
