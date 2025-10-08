package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import wq4.l96;
import wq4.m96;

/* loaded from: classes6.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final n f89012d = new n();

    public n() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        if (xi1.a0.f423974g) {
            m96 m96Var = new m96();
            m96Var.f404783d = 6;
            m96Var.f404784e = (int) (System.currentTimeMillis() / 1000);
            oh5.g gVar = xi1.a0.f423973f;
            m96Var.f404786g = (String) ((oh5.n) gVar).getValue();
            m96Var.f404792p = (String) ((oh5.n) gVar).getValue();
            return m96Var;
        }
        l96 l96VarF = uk1.l.f(6);
        m96 m96Var2 = new m96();
        m96Var2.f404786g = v1.a(l96VarF) + "videoPrefetcher.js";
        m96Var2.f404792p = l96VarF.f403874f;
        m96Var2.f404784e = l96VarF.f403873e;
        return m96Var2;
    }
}
