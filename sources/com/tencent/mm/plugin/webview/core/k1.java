package com.tencent.mm.plugin.webview.core;

import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes6.dex */
public final class k1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public static final k1 f171836d = new k1();

    public k1() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        IPCString it = (IPCString) obj;
        kotlin.jvm.internal.o.g(it, "it");
        String str = it.f64406d;
        if (str == null || wk5.n0.K(str)) {
            m1.f171859e = false;
        } else {
            m1 m1Var = m1.f171855a;
            String value = it.f64406d;
            kotlin.jvm.internal.o.f(value, "value");
            ((r4) ((oh5.n) m1.f171858d).getValue()).A("AdWUID", value);
        }
        return oh5.f0.f319900a;
    }
}
