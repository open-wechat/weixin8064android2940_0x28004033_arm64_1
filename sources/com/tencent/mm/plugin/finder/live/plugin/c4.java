package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class c4 implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ t4 f106185d;

    /* renamed from: e */
    public final /* synthetic */ String f106186e;

    public c4(t4 t4Var, String str) {
        this.f106185d = t4Var;
        this.f106186e = str;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        if (g4Var.z()) {
            g4Var.f(this.f106185d.f108356p0, this.f106186e);
        }
    }
}
