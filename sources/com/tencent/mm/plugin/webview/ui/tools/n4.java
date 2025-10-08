package com.tencent.mm.plugin.webview.ui.tools;

import java.util.List;

/* loaded from: classes6.dex */
public final class n4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ o4 f175791d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n4(o4 o4Var) {
        super(1);
        this.f175791d = o4Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        List resp = (List) obj;
        kotlin.jvm.internal.o.g(resp, "resp");
        o4 o4Var = this.f175791d;
        o4Var.f176562a = resp;
        o4Var.f176563b.countDown();
        return oh5.f0.f319900a;
    }
}
