package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

/* loaded from: classes.dex */
public final class a4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final a4 f175866d = new a4();

    public a4() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.sdk.platformtools.r4 r4VarH = com.tencent.mm.sdk.platformtools.r4.H("PrefechLocalData");
        kotlin.jvm.internal.o.f(r4VarH, "getMMKV(...)");
        return new com.tencent.mm.sdk.platformtools.y3(r4VarH, 2592000L);
    }
}
