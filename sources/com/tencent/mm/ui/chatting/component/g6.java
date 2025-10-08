package com.tencent.mm.ui.chatting.component;

import android.view.ViewGroup;

/* loaded from: classes7.dex */
public final class g6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ j6 f187422d;

    /* renamed from: e */
    public final /* synthetic */ i6 f187423e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g6(j6 j6Var, i6 i6Var) {
        super(0);
        this.f187422d = j6Var;
        this.f187423e = i6Var;
    }

    @Override // di5.a
    public Object invoke() {
        ViewGroup viewGroupD;
        com.tencent.mm.pluginsdk.ui.tools.m3 m3VarO = this.f187422d.f186947d.o();
        if (m3VarO == null || (viewGroupD = m3VarO.d()) == null) {
            return null;
        }
        viewGroupD.addOnLayoutChangeListener(new f6(this.f187423e));
        return oh5.f0.f319900a;
    }
}
