package com.tencent.mm.plugin.brandservice.ui.timeline;

import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.plugin.magicbrush.t6;
import com.tencent.mm.vfs.w6;

/* loaded from: classes.dex */
public final class c2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizTestUI f88690d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(BizTestUI bizTestUI) {
        super(0);
        this.f88690d = bizTestUI;
    }

    @Override // di5.a
    public Object invoke() {
        w6.f(kh4.w.A);
        w6.f(((t6) ((com.tencent.mm.plugin.magicbrush.j4) bv4.n0.c(com.tencent.mm.plugin.magicbrush.j4.class))).ga().concat("mbpkgs/"));
        ((w33.e) ((x33.i) bv4.n0.c(x33.i.class))).aa(FlattProperty.PROC_ALL);
        w6.f(vj0.b.D() + "webcompt_debug/jsapi");
        BizTestUI.K6(this.f88690d);
        return oh5.f0.f319900a;
    }
}
