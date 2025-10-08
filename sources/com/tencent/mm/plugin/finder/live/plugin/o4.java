package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class o4 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t4 f107677d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f107678e;

    public o4(t4 t4Var, String str) {
        this.f107677d = t4Var;
        this.f107678e = str;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        if (g4Var.z()) {
            g4Var.f(this.f107677d.f108356p0, this.f107678e);
        }
    }
}
