package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

/* loaded from: classes6.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ gj4.m f175982d;

    /* renamed from: e */
    public final /* synthetic */ String f175983e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(gj4.m mVar, String str) {
        super(0);
        this.f175982d = mVar;
        this.f175983e = str;
    }

    @Override // di5.a
    public Object invoke() {
        String str = h0.f176081e;
        String str2 = this.f175983e;
        if (str2 == null) {
            str2 = "";
        }
        this.f175982d.c(str, str2, null);
        h0.f176081e = "";
        return oh5.f0.f319900a;
    }
}
