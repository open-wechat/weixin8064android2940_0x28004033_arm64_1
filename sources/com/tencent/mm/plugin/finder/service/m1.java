package com.tencent.mm.plugin.finder.service;

import pp2.g5;
import pp2.ua;

/* loaded from: classes9.dex */
public final class m1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g5 f118694d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(g5 g5Var) {
        super(1);
        this.f118694d = g5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ua it = (ua) obj;
        kotlin.jvm.internal.o.g(it, "it");
        StringBuilder sb6 = new StringBuilder("[getFinderMsgContactByListenBuffer] completed! result=");
        b32.s1 s1Var = (b32.s1) it;
        sb6.append(s1Var.O0());
        sb6.append('=');
        sb6.append(s1Var.G0());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ContactService", sb6.toString(), null);
        g5 g5Var = this.f118694d;
        if (g5Var != null) {
            g5Var.a(it);
        }
        return oh5.f0.f319900a;
    }
}
