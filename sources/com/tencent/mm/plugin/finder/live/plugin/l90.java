package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes.dex */
public final class l90 implements vj.da {

    /* renamed from: a */
    public final /* synthetic */ w90 f107292a;

    public l90(w90 w90Var) {
        this.f107292a = w90Var;
    }

    @Override // vj.da
    public void a(String listenId, gf5.qz qzVar, boolean z16, gf5.sz szVar) {
        kotlin.jvm.internal.o.g(listenId, "listenId");
        if (z16) {
            boolean z17 = false;
            if (qzVar != null && !qzVar.f243824f) {
                z17 = true;
            }
            w90.a(this.f107292a, "likeTingCallback", z17);
        }
    }
}
