package com.tencent.mm.plugin.webview.webcompt;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final u f177745d = new u();

    public u() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        h0 h0Var = f1.f177608e;
        if (f1.f177614k) {
            m2.j("MicroMsg.WebComponent", "jsEngine resume", null);
            f1.f177614k = false;
            h0.b(h0Var).resume();
        }
        return oh5.f0.f319900a;
    }
}
