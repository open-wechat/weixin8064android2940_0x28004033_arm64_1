package com.tencent.mm.plugin.mv.ui.uic;

/* loaded from: classes10.dex */
public final class q4 implements ya3.f {

    /* renamed from: a */
    public final /* synthetic */ v4 f142568a;

    public q4(v4 v4Var) {
        this.f142568a = v4Var;
    }

    @Override // ya3.f
    public void a(int i16, ya3.c item) {
        kotlin.jvm.internal.o.g(item, "item");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMvMakerFlexEditUIC", "OnDelBtnClicked, pos:" + i16 + ", type:" + item.f433456e, null);
        v4 v4Var = this.f142568a;
        ya3.f fVar = v4Var.f142680o;
        if (fVar != null) {
            fVar.a(i16, item);
        }
        v4Var.f142676h.t(item);
        v4Var.f142676h.C();
    }
}
