package com.tencent.mm.ui.mvvm.uic.conversation.recent;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x25.l0 f196151d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(x25.l0 l0Var) {
        super(1);
        this.f196151d = l0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ArrayList<s25.j> it = (ArrayList) obj;
        kotlin.jvm.internal.o.g(it, "it");
        for (s25.j jVar : it) {
            x25.l0 l0Var = this.f196151d;
            jVar.f351545x = l0Var.e();
            jVar.f351544w = l0Var.f(jVar.f351530f);
        }
        return oh5.f0.f319900a;
    }
}
