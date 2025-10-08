package com.tencent.mm.ui.mvvm.uic.conversation.recent;

import java.util.HashSet;
import nt0.b2;

/* loaded from: classes.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public static final p0 f196176d = new p0();

    public p0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof x25.f0)) {
            HashSet hashSet = state.f419611p;
            hashSet.add("weixin");
            hashSet.addAll(b2.g());
            hashSet.addAll(b2.f());
            hashSet.remove("conversationboxservice");
            hashSet.remove("opencustomerservicemsg");
            hashSet.remove("filehelper");
        }
        return oh5.f0.f319900a;
    }
}
