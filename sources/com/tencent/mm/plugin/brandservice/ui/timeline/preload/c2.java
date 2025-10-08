package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

/* loaded from: classes6.dex */
public final class c2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ fl1.o f88839d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(fl1.o oVar) {
        super(1);
        this.f88839d = oVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            sj1.u uVar = (sj1.u) rg0.j1.s(sj1.u.class);
            fl1.o oVar = this.f88839d;
            ((rj1.f0) uVar).e(oVar.p(), (String) ((oh5.n) oVar.f231291o).getValue(), "itemExpose", null);
        }
        return oh5.f0.f319900a;
    }
}
