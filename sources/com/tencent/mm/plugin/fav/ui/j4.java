package com.tencent.mm.plugin.fav.ui;

/* loaded from: classes13.dex */
public class j4 implements nb {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k4 f95527a;

    public j4(k4 k4Var) {
        this.f95527a = k4Var;
    }

    @Override // com.tencent.mm.plugin.fav.ui.nb
    public void a() {
        com.tencent.mm.plugin.fav.ui.adapter.c cVar = this.f95527a.f95543f.f95566a.f94855o;
        if (cVar != null) {
            cVar.c();
            com.tencent.mm.sdk.platformtools.x3.h(new i4(this));
        }
    }
}
