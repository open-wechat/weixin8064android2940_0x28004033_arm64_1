package com.tencent.mm.plugin.webview.webcompt;

/* loaded from: classes6.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final t f177723d = new t();

    public t() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("webcompt://");
        h0 h0Var = f1.f177608e;
        sb6.append(((lf0.g) ((oh5.n) f1.f177609f).getValue()).getString("iframeUrlPattern"));
        return sb6.toString();
    }
}
