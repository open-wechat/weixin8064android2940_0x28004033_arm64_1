package com.tencent.mm.ui.mvvm.uic.conversation.recent;

/* loaded from: classes.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final i0 f196156d = new i0();

    public i0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        if (((x25.e) state.a(x25.e.class)) != null) {
            state.f419605g |= 64;
        }
        if (((x25.b) state.a(x25.b.class)) != null) {
            state.f419605g &= -65;
            state.f419610o.clear();
        }
        return oh5.f0.f319900a;
    }
}
