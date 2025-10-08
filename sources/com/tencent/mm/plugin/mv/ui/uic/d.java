package com.tencent.mm.plugin.mv.ui.uic;

/* loaded from: classes4.dex */
public final class d extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final d f142277d = new d();

    public d() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        hb3.a state = (hb3.a) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof hb3.b)) {
            state.f260458e = ((hb3.b) dVar).f260460b;
        }
        if (dVar != null && (dVar instanceof hb3.d)) {
            state.f260459f = ((hb3.d) dVar).f260466c;
        }
        return oh5.f0.f319900a;
    }
}
