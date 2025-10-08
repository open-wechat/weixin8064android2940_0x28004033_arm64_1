package com.tencent.mm.plugin.webview.webcompt;

/* loaded from: classes6.dex */
public final class q1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ r1 f177696d;

    /* renamed from: e */
    public final /* synthetic */ String f177697e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(r1 r1Var, String str) {
        super(1);
        this.f177696d = r1Var;
        this.f177697e = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        r1.a(this.f177696d, "WeixinWebCompt._callback(" + a.c(this.f177697e) + ',' + it + ')');
        return oh5.f0.f319900a;
    }
}
